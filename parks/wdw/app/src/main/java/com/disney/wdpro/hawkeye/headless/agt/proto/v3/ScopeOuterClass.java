package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.h1;
import com.google.protobuf.j;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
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

/* JADX INFO: loaded from: classes33.dex */
public final class ScopeOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000bScope.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\"É\u0002\n\u0005Scope\u0012X\n\u000bbearerToken\u0018\u0001 \u0001(\u000b2A.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope.BearerTokenH\u0000\u0012r\n\u0018bearerTokenWithPartition\u0018\u0002 \u0001(\u000b2N.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope.BearerTokenWithPartitionH\u0000\u001a\u001c\n\u000bBearerToken\u0012\r\n\u0005token\u0018\u0001 \u0001(\t\u001aL\n\u0018BearerTokenWithPartition\u0012\r\n\u0005token\u0018\u0001 \u0001(\t\u0012\u0011\n\tpartition\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006userId\u0018\u0003 \u0001(\tB\u0006\n\u0004typeb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable;

    public static final class Scope extends k0 implements ScopeOrBuilder {
        public static final int BEARERTOKENWITHPARTITION_FIELD_NUMBER = 2;
        public static final int BEARERTOKEN_FIELD_NUMBER = 1;
        private static final Scope DEFAULT_INSTANCE = new Scope();
        private static final y1<Scope> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int typeCase_;
        private Object type_;

        public static final class BearerToken extends k0 implements BearerTokenOrBuilder {
            private static final BearerToken DEFAULT_INSTANCE = new BearerToken();
            private static final y1<BearerToken> PARSER = new a();
            public static final int TOKEN_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private volatile Object token_;

            class a extends com.google.protobuf.c<BearerToken> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public BearerToken j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = BearerToken.newBuilder();
                    try {
                        builderNewBuilder.m9587mergeFrom(kVar, zVar);
                        return builderNewBuilder.m9566buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m9566buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m9566buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m9566buildPartial());
                    }
                }
            }

            public static BearerToken getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m9560toBuilder();
            }

            public static BearerToken parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.z(PARSER, inputStream);
            }

            public static BearerToken parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (BearerToken) PARSER.i(byteBuffer);
            }

            public static y1<BearerToken> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public Builder x(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BearerToken)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                BearerToken bearerToken = (BearerToken) obj;
                return getToken().equals(bearerToken.getToken()) && getUnknownFields().equals(bearerToken.getUnknownFields());
            }

            public y1<BearerToken> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = (!k0.u(this.token_) ? k0.l(1, this.token_) : 0) + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = iL;
                return iL;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strK = ((j) obj).K();
                this.token_ = strK;
                return strK;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
            public j getTokenBytes() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarR = j.r((String) obj);
                this.token_ = jVarR;
                return jVarR;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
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
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable.d(BearerToken.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                if (!k0.u(this.token_)) {
                    k0.I(mVar, 1, this.token_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object y(k0.h hVar) {
                return new BearerToken();
            }

            public static final class Builder extends k0.b<Builder> implements BearerTokenOrBuilder {
                private Object token_;

                public static final q.b getDescriptor() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
                }

                public Builder clearToken() {
                    this.token_ = BearerToken.getDefaultInstance().getToken();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                public q.b getDescriptorForType() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                public String getToken() {
                    Object obj = this.token_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strK = ((j) obj).K();
                    this.token_ = strK;
                    return strK;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                public j getTokenBytes() {
                    Object obj = this.token_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarR = j.r((String) obj);
                    this.token_ = jVarR;
                    return jVarR;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable.d(BearerToken.class, Builder.class);
                }

                public Builder setToken(String str) {
                    str.getClass();
                    this.token_ = str;
                    z();
                    return this;
                }

                public Builder setTokenBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.token_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.token_ = "";
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9562addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public BearerToken m9564build() throws v2 {
                    BearerToken bearerTokenM9566buildPartial = m9566buildPartial();
                    if (bearerTokenM9566buildPartial.isInitialized()) {
                        return bearerTokenM9566buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(bearerTokenM9566buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public BearerToken m9566buildPartial() {
                    BearerToken bearerToken = new BearerToken(this);
                    bearerToken.token_ = this.token_;
                    y();
                    return bearerToken;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9572clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public BearerToken mo9556getDefaultInstanceForType() {
                    return BearerToken.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9592setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9594setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9596setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9575clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9590mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.token_ = "";
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9570clear() {
                    super.clear();
                    this.token_ = "";
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9581clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9585mergeFrom(h1 h1Var) {
                    if (h1Var instanceof BearerToken) {
                        return mergeFrom((BearerToken) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(BearerToken bearerToken) {
                    if (bearerToken == BearerToken.getDefaultInstance()) {
                        return this;
                    }
                    if (!bearerToken.getToken().isEmpty()) {
                        this.token_ = bearerToken.token_;
                        z();
                    }
                    m9590mergeUnknownFields(bearerToken.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9587mergeFrom(k kVar, z zVar) throws IOException {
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

            private BearerToken(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(BearerToken bearerToken) {
                return DEFAULT_INSTANCE.m9560toBuilder().mergeFrom(bearerToken);
            }

            public static BearerToken parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (BearerToken) PARSER.l(byteBuffer, zVar);
            }

            public static BearerToken parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.A(PARSER, inputStream, zVar);
            }

            public static BearerToken parseFrom(j jVar) throws n0 {
                return (BearerToken) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public BearerToken mo9556getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9558newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9560toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private BearerToken() {
                this.memoizedIsInitialized = (byte) -1;
                this.token_ = "";
            }

            public static BearerToken parseFrom(j jVar, z zVar) throws n0 {
                return (BearerToken) PARSER.b(jVar, zVar);
            }

            public static BearerToken parseFrom(byte[] bArr) throws n0 {
                return (BearerToken) PARSER.a(bArr);
            }

            public static BearerToken parseFrom(byte[] bArr, z zVar) throws n0 {
                return (BearerToken) PARSER.m(bArr, zVar);
            }

            public static BearerToken parseFrom(InputStream inputStream) throws IOException {
                return k0.D(PARSER, inputStream);
            }

            public static BearerToken parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.E(PARSER, inputStream, zVar);
            }

            public static BearerToken parseFrom(k kVar) throws IOException {
                return k0.B(PARSER, kVar);
            }

            public static BearerToken parseFrom(k kVar, z zVar) throws IOException {
                return k0.C(PARSER, kVar, zVar);
            }
        }

        public interface BearerTokenOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo9556getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo9556getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            /* synthetic */ Object getField(q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            String getToken();

            j getTokenBytes();

            /* synthetic */ x2 getUnknownFields();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        public static final class BearerTokenWithPartition extends k0 implements BearerTokenWithPartitionOrBuilder {
            private static final BearerTokenWithPartition DEFAULT_INSTANCE = new BearerTokenWithPartition();
            private static final y1<BearerTokenWithPartition> PARSER = new a();
            public static final int PARTITION_FIELD_NUMBER = 2;
            public static final int TOKEN_FIELD_NUMBER = 1;
            public static final int USERID_FIELD_NUMBER = 3;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private volatile Object partition_;
            private volatile Object token_;
            private volatile Object userId_;

            class a extends com.google.protobuf.c<BearerTokenWithPartition> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public BearerTokenWithPartition j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = BearerTokenWithPartition.newBuilder();
                    try {
                        builderNewBuilder.m9629mergeFrom(kVar, zVar);
                        return builderNewBuilder.m9608buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m9608buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m9608buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m9608buildPartial());
                    }
                }
            }

            public static BearerTokenWithPartition getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m9602toBuilder();
            }

            public static BearerTokenWithPartition parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.z(PARSER, inputStream);
            }

            public static BearerTokenWithPartition parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (BearerTokenWithPartition) PARSER.i(byteBuffer);
            }

            public static y1<BearerTokenWithPartition> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public Builder x(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof BearerTokenWithPartition)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                BearerTokenWithPartition bearerTokenWithPartition = (BearerTokenWithPartition) obj;
                return getToken().equals(bearerTokenWithPartition.getToken()) && getPartition().equals(bearerTokenWithPartition.getPartition()) && getUserId().equals(bearerTokenWithPartition.getUserId()) && getUnknownFields().equals(bearerTokenWithPartition.getUnknownFields());
            }

            public y1<BearerTokenWithPartition> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public String getPartition() {
                Object obj = this.partition_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strK = ((j) obj).K();
                this.partition_ = strK;
                return strK;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public j getPartitionBytes() {
                Object obj = this.partition_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarR = j.r((String) obj);
                this.partition_ = jVarR;
                return jVarR;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = !k0.u(this.token_) ? k0.l(1, this.token_) : 0;
                if (!k0.u(this.partition_)) {
                    iL += k0.l(2, this.partition_);
                }
                if (!k0.u(this.userId_)) {
                    iL += k0.l(3, this.userId_);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public String getToken() {
                Object obj = this.token_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strK = ((j) obj).K();
                this.token_ = strK;
                return strK;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public j getTokenBytes() {
                Object obj = this.token_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarR = j.r((String) obj);
                this.token_ = jVarR;
                return jVarR;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public String getUserId() {
                Object obj = this.userId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strK = ((j) obj).K();
                this.userId_ = strK;
                return strK;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            public j getUserIdBytes() {
                Object obj = this.userId_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarR = j.r((String) obj);
                this.userId_ = jVarR;
                return jVarR;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getToken().hashCode()) * 37) + 2) * 53) + getPartition().hashCode()) * 37) + 3) * 53) + getUserId().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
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
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable.d(BearerTokenWithPartition.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                if (!k0.u(this.token_)) {
                    k0.I(mVar, 1, this.token_);
                }
                if (!k0.u(this.partition_)) {
                    k0.I(mVar, 2, this.partition_);
                }
                if (!k0.u(this.userId_)) {
                    k0.I(mVar, 3, this.userId_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object y(k0.h hVar) {
                return new BearerTokenWithPartition();
            }

            public static final class Builder extends k0.b<Builder> implements BearerTokenWithPartitionOrBuilder {
                private Object partition_;
                private Object token_;
                private Object userId_;

                public static final q.b getDescriptor() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
                }

                public Builder clearPartition() {
                    this.partition_ = BearerTokenWithPartition.getDefaultInstance().getPartition();
                    z();
                    return this;
                }

                public Builder clearToken() {
                    this.token_ = BearerTokenWithPartition.getDefaultInstance().getToken();
                    z();
                    return this;
                }

                public Builder clearUserId() {
                    this.userId_ = BearerTokenWithPartition.getDefaultInstance().getUserId();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public q.b getDescriptorForType() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public String getPartition() {
                    Object obj = this.partition_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strK = ((j) obj).K();
                    this.partition_ = strK;
                    return strK;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public j getPartitionBytes() {
                    Object obj = this.partition_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarR = j.r((String) obj);
                    this.partition_ = jVarR;
                    return jVarR;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public String getToken() {
                    Object obj = this.token_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strK = ((j) obj).K();
                    this.token_ = strK;
                    return strK;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public j getTokenBytes() {
                    Object obj = this.token_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarR = j.r((String) obj);
                    this.token_ = jVarR;
                    return jVarR;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public String getUserId() {
                    Object obj = this.userId_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strK = ((j) obj).K();
                    this.userId_ = strK;
                    return strK;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public j getUserIdBytes() {
                    Object obj = this.userId_;
                    if (!(obj instanceof String)) {
                        return (j) obj;
                    }
                    j jVarR = j.r((String) obj);
                    this.userId_ = jVarR;
                    return jVarR;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable.d(BearerTokenWithPartition.class, Builder.class);
                }

                public Builder setPartition(String str) {
                    str.getClass();
                    this.partition_ = str;
                    z();
                    return this;
                }

                public Builder setPartitionBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.partition_ = jVar;
                    z();
                    return this;
                }

                public Builder setToken(String str) {
                    str.getClass();
                    this.token_ = str;
                    z();
                    return this;
                }

                public Builder setTokenBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.token_ = jVar;
                    z();
                    return this;
                }

                public Builder setUserId(String str) {
                    str.getClass();
                    this.userId_ = str;
                    z();
                    return this;
                }

                public Builder setUserIdBytes(j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.userId_ = jVar;
                    z();
                    return this;
                }

                private Builder() {
                    this.token_ = "";
                    this.partition_ = "";
                    this.userId_ = "";
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9604addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public BearerTokenWithPartition m9606build() throws v2 {
                    BearerTokenWithPartition bearerTokenWithPartitionM9608buildPartial = m9608buildPartial();
                    if (bearerTokenWithPartitionM9608buildPartial.isInitialized()) {
                        return bearerTokenWithPartitionM9608buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(bearerTokenWithPartitionM9608buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public BearerTokenWithPartition m9608buildPartial() {
                    BearerTokenWithPartition bearerTokenWithPartition = new BearerTokenWithPartition(this);
                    bearerTokenWithPartition.token_ = this.token_;
                    bearerTokenWithPartition.partition_ = this.partition_;
                    bearerTokenWithPartition.userId_ = this.userId_;
                    y();
                    return bearerTokenWithPartition;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9614clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public BearerTokenWithPartition mo9598getDefaultInstanceForType() {
                    return BearerTokenWithPartition.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9634setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9636setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9638setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9617clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m9632mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9612clear() {
                    super.clear();
                    this.token_ = "";
                    this.partition_ = "";
                    this.userId_ = "";
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.token_ = "";
                    this.partition_ = "";
                    this.userId_ = "";
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9623clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9627mergeFrom(h1 h1Var) {
                    if (h1Var instanceof BearerTokenWithPartition) {
                        return mergeFrom((BearerTokenWithPartition) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(BearerTokenWithPartition bearerTokenWithPartition) {
                    if (bearerTokenWithPartition == BearerTokenWithPartition.getDefaultInstance()) {
                        return this;
                    }
                    if (!bearerTokenWithPartition.getToken().isEmpty()) {
                        this.token_ = bearerTokenWithPartition.token_;
                        z();
                    }
                    if (!bearerTokenWithPartition.getPartition().isEmpty()) {
                        this.partition_ = bearerTokenWithPartition.partition_;
                        z();
                    }
                    if (!bearerTokenWithPartition.getUserId().isEmpty()) {
                        this.userId_ = bearerTokenWithPartition.userId_;
                        z();
                    }
                    m9632mergeUnknownFields(bearerTokenWithPartition.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m9629mergeFrom(k kVar, z zVar) throws IOException {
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
                                        this.partition_ = kVar.K();
                                    } else if (iL != 26) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.userId_ = kVar.K();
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

            private BearerTokenWithPartition(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(BearerTokenWithPartition bearerTokenWithPartition) {
                return DEFAULT_INSTANCE.m9602toBuilder().mergeFrom(bearerTokenWithPartition);
            }

            public static BearerTokenWithPartition parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (BearerTokenWithPartition) PARSER.l(byteBuffer, zVar);
            }

            public static BearerTokenWithPartition parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.A(PARSER, inputStream, zVar);
            }

            public static BearerTokenWithPartition parseFrom(j jVar) throws n0 {
                return (BearerTokenWithPartition) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.Scope.BearerTokenWithPartitionOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public BearerTokenWithPartition mo9598getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9600newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9602toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private BearerTokenWithPartition() {
                this.memoizedIsInitialized = (byte) -1;
                this.token_ = "";
                this.partition_ = "";
                this.userId_ = "";
            }

            public static BearerTokenWithPartition parseFrom(j jVar, z zVar) throws n0 {
                return (BearerTokenWithPartition) PARSER.b(jVar, zVar);
            }

            public static BearerTokenWithPartition parseFrom(byte[] bArr) throws n0 {
                return (BearerTokenWithPartition) PARSER.a(bArr);
            }

            public static BearerTokenWithPartition parseFrom(byte[] bArr, z zVar) throws n0 {
                return (BearerTokenWithPartition) PARSER.m(bArr, zVar);
            }

            public static BearerTokenWithPartition parseFrom(InputStream inputStream) throws IOException {
                return k0.D(PARSER, inputStream);
            }

            public static BearerTokenWithPartition parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.E(PARSER, inputStream, zVar);
            }

            public static BearerTokenWithPartition parseFrom(k kVar) throws IOException {
                return k0.B(PARSER, kVar);
            }

            public static BearerTokenWithPartition parseFrom(k kVar, z zVar) throws IOException {
                return k0.C(PARSER, kVar, zVar);
            }
        }

        public interface BearerTokenWithPartitionOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo9598getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo9598getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            /* synthetic */ Object getField(q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            String getPartition();

            j getPartitionBytes();

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            String getToken();

            j getTokenBytes();

            /* synthetic */ x2 getUnknownFields();

            String getUserId();

            j getUserIdBytes();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        public enum TypeCase implements m0.c {
            BEARERTOKEN(1),
            BEARERTOKENWITHPARTITION(2),
            TYPE_NOT_SET(0);

            private final int value;

            TypeCase(int i) {
                this.value = i;
            }

            public static TypeCase forNumber(int i) {
                if (i == 0) {
                    return TYPE_NOT_SET;
                }
                if (i == 1) {
                    return BEARERTOKEN;
                }
                if (i != 2) {
                    return null;
                }
                return BEARERTOKENWITHPARTITION;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static TypeCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<Scope> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Scope j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Scope.newBuilder();
                try {
                    builderNewBuilder.m9665mergeFrom(kVar, zVar);
                    return builderNewBuilder.m9644buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m9644buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m9644buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m9644buildPartial());
                }
            }
        }

        public static Scope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m9554toBuilder();
        }

        public static Scope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static Scope parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Scope) PARSER.i(byteBuffer);
        }

        public static y1<Scope> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Scope)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Scope scope = (Scope) obj;
            if (!getTypeCase().equals(scope.getTypeCase())) {
                return false;
            }
            int i = this.typeCase_;
            if (i != 1) {
                if (i == 2 && !getBearerTokenWithPartition().equals(scope.getBearerTokenWithPartition())) {
                    return false;
                }
            } else if (!getBearerToken().equals(scope.getBearerToken())) {
                return false;
            }
            return getUnknownFields().equals(scope.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerToken getBearerToken() {
            return this.typeCase_ == 1 ? (BearerToken) this.type_ : BearerToken.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerTokenOrBuilder getBearerTokenOrBuilder() {
            return this.typeCase_ == 1 ? (BearerToken) this.type_ : BearerToken.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerTokenWithPartition getBearerTokenWithPartition() {
            return this.typeCase_ == 2 ? (BearerTokenWithPartition) this.type_ : BearerTokenWithPartition.getDefaultInstance();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public BearerTokenWithPartitionOrBuilder getBearerTokenWithPartitionOrBuilder() {
            return this.typeCase_ == 2 ? (BearerTokenWithPartition) this.type_ : BearerTokenWithPartition.getDefaultInstance();
        }

        public y1<Scope> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.typeCase_ == 1 ? m.G(1, (BearerToken) this.type_) : 0;
            if (this.typeCase_ == 2) {
                iG += m.G(2, (BearerTokenWithPartition) this.type_);
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public boolean hasBearerToken() {
            return this.typeCase_ == 1;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        public boolean hasBearerTokenWithPartition() {
            return this.typeCase_ == 2;
        }

        public int hashCode() {
            int i;
            int iHashCode;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode2 = 779 + getDescriptor().hashCode();
            int i3 = this.typeCase_;
            if (i3 != 1) {
                if (i3 == 2) {
                    i = ((iHashCode2 * 37) + 2) * 53;
                    iHashCode = getBearerTokenWithPartition().hashCode();
                }
                int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
                return iHashCode3;
            }
            i = ((iHashCode2 * 37) + 1) * 53;
            iHashCode = getBearerToken().hashCode();
            iHashCode2 = i + iHashCode;
            int iHashCode4 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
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
            return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable.d(Scope.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.typeCase_ == 1) {
                mVar.J0(1, (BearerToken) this.type_);
            }
            if (this.typeCase_ == 2) {
                mVar.J0(2, (BearerTokenWithPartition) this.type_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new Scope();
        }

        public static final class Builder extends k0.b<Builder> implements ScopeOrBuilder {
            private l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> bearerTokenBuilder_;
            private l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> bearerTokenWithPartitionBuilder_;
            private int typeCase_;
            private Object type_;

            private l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> C() {
                if (this.bearerTokenBuilder_ == null) {
                    if (this.typeCase_ != 1) {
                        this.type_ = BearerToken.getDefaultInstance();
                    }
                    this.bearerTokenBuilder_ = new l2<>((BearerToken) this.type_, p(), w());
                    this.type_ = null;
                }
                this.typeCase_ = 1;
                z();
                return this.bearerTokenBuilder_;
            }

            private l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> D() {
                if (this.bearerTokenWithPartitionBuilder_ == null) {
                    if (this.typeCase_ != 2) {
                        this.type_ = BearerTokenWithPartition.getDefaultInstance();
                    }
                    this.bearerTokenWithPartitionBuilder_ = new l2<>((BearerTokenWithPartition) this.type_, p(), w());
                    this.type_ = null;
                }
                this.typeCase_ = 2;
                z();
                return this.bearerTokenWithPartitionBuilder_;
            }

            public static final q.b getDescriptor() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
            }

            public Builder clearBearerToken() {
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ == 1) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        z();
                    }
                    return this;
                }
                if (this.typeCase_ == 1) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearBearerTokenWithPartition() {
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var = this.bearerTokenWithPartitionBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ == 2) {
                        this.typeCase_ = 0;
                        this.type_ = null;
                        z();
                    }
                    return this;
                }
                if (this.typeCase_ == 2) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                }
                l2Var.c();
                return this;
            }

            public Builder clearType() {
                this.typeCase_ = 0;
                this.type_ = null;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerToken getBearerToken() {
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                if (l2Var == null) {
                    return this.typeCase_ == 1 ? (BearerToken) this.type_ : BearerToken.getDefaultInstance();
                }
                return this.typeCase_ == 1 ? l2Var.f() : BearerToken.getDefaultInstance();
            }

            public BearerToken.Builder getBearerTokenBuilder() {
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerTokenOrBuilder getBearerTokenOrBuilder() {
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var;
                int i = this.typeCase_;
                if (i != 1 || (l2Var = this.bearerTokenBuilder_) == null) {
                    return i == 1 ? (BearerToken) this.type_ : BearerToken.getDefaultInstance();
                }
                return (BearerTokenOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerTokenWithPartition getBearerTokenWithPartition() {
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var = this.bearerTokenWithPartitionBuilder_;
                if (l2Var == null) {
                    return this.typeCase_ == 2 ? (BearerTokenWithPartition) this.type_ : BearerTokenWithPartition.getDefaultInstance();
                }
                return this.typeCase_ == 2 ? l2Var.f() : BearerTokenWithPartition.getDefaultInstance();
            }

            public BearerTokenWithPartition.Builder getBearerTokenWithPartitionBuilder() {
                return D().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public BearerTokenWithPartitionOrBuilder getBearerTokenWithPartitionOrBuilder() {
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var;
                int i = this.typeCase_;
                if (i != 2 || (l2Var = this.bearerTokenWithPartitionBuilder_) == null) {
                    return i == 2 ? (BearerTokenWithPartition) this.type_ : BearerTokenWithPartition.getDefaultInstance();
                }
                return (BearerTokenWithPartitionOrBuilder) l2Var.g();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public q.b getDescriptorForType() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public boolean hasBearerToken() {
                return this.typeCase_ == 1;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public boolean hasBearerTokenWithPartition() {
                return this.typeCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeBearerToken(BearerToken bearerToken) {
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ != 1 || this.type_ == BearerToken.getDefaultInstance()) {
                        this.type_ = bearerToken;
                    } else {
                        this.type_ = BearerToken.newBuilder((BearerToken) this.type_).mergeFrom(bearerToken).m9566buildPartial();
                    }
                    z();
                } else if (this.typeCase_ == 1) {
                    l2Var.h(bearerToken);
                } else {
                    l2Var.j(bearerToken);
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder mergeBearerTokenWithPartition(BearerTokenWithPartition bearerTokenWithPartition) {
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var = this.bearerTokenWithPartitionBuilder_;
                if (l2Var == null) {
                    if (this.typeCase_ != 2 || this.type_ == BearerTokenWithPartition.getDefaultInstance()) {
                        this.type_ = bearerTokenWithPartition;
                    } else {
                        this.type_ = BearerTokenWithPartition.newBuilder((BearerTokenWithPartition) this.type_).mergeFrom(bearerTokenWithPartition).m9608buildPartial();
                    }
                    z();
                } else if (this.typeCase_ == 2) {
                    l2Var.h(bearerTokenWithPartition);
                } else {
                    l2Var.j(bearerTokenWithPartition);
                }
                this.typeCase_ = 2;
                return this;
            }

            protected k0.g r() {
                return ScopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable.d(Scope.class, Builder.class);
            }

            public Builder setBearerToken(BearerToken bearerToken) {
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                if (l2Var == null) {
                    bearerToken.getClass();
                    this.type_ = bearerToken;
                    z();
                } else {
                    l2Var.j(bearerToken);
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder setBearerTokenWithPartition(BearerTokenWithPartition bearerTokenWithPartition) {
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var = this.bearerTokenWithPartitionBuilder_;
                if (l2Var == null) {
                    bearerTokenWithPartition.getClass();
                    this.type_ = bearerTokenWithPartition;
                    z();
                } else {
                    l2Var.j(bearerTokenWithPartition);
                }
                this.typeCase_ = 2;
                return this;
            }

            private Builder() {
                this.typeCase_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9640addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Scope m9642build() throws v2 {
                Scope scopeM9644buildPartial = m9644buildPartial();
                if (scopeM9644buildPartial.isInitialized()) {
                    return scopeM9644buildPartial;
                }
                throw com.google.protobuf.a.a.k(scopeM9644buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Scope m9644buildPartial() {
                Scope scope = new Scope(this);
                if (this.typeCase_ == 1) {
                    l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                    if (l2Var == null) {
                        scope.type_ = this.type_;
                    } else {
                        scope.type_ = l2Var.b();
                    }
                }
                if (this.typeCase_ == 2) {
                    l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var2 = this.bearerTokenWithPartitionBuilder_;
                    if (l2Var2 == null) {
                        scope.type_ = this.type_;
                    } else {
                        scope.type_ = l2Var2.b();
                    }
                }
                scope.typeCase_ = this.typeCase_;
                y();
                return scope;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9650clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Scope mo9550getDefaultInstanceForType() {
                return Scope.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9670setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9672setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9674setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9653clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m9668mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.typeCase_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9648clear() {
                super.clear();
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                if (l2Var != null) {
                    l2Var.c();
                }
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var2 = this.bearerTokenWithPartitionBuilder_;
                if (l2Var2 != null) {
                    l2Var2.c();
                }
                this.typeCase_ = 0;
                this.type_ = null;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9659clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9663mergeFrom(h1 h1Var) {
                if (h1Var instanceof Scope) {
                    return mergeFrom((Scope) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setBearerToken(BearerToken.Builder builder) {
                l2<BearerToken, BearerToken.Builder, BearerTokenOrBuilder> l2Var = this.bearerTokenBuilder_;
                if (l2Var == null) {
                    this.type_ = builder.m9564build();
                    z();
                } else {
                    l2Var.j(builder.m9564build());
                }
                this.typeCase_ = 1;
                return this;
            }

            public Builder setBearerTokenWithPartition(BearerTokenWithPartition.Builder builder) {
                l2<BearerTokenWithPartition, BearerTokenWithPartition.Builder, BearerTokenWithPartitionOrBuilder> l2Var = this.bearerTokenWithPartitionBuilder_;
                if (l2Var == null) {
                    this.type_ = builder.m9606build();
                    z();
                } else {
                    l2Var.j(builder.m9606build());
                }
                this.typeCase_ = 2;
                return this;
            }

            public Builder mergeFrom(Scope scope) {
                if (scope == Scope.getDefaultInstance()) {
                    return this;
                }
                int i = a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase[scope.getTypeCase().ordinal()];
                if (i == 1) {
                    mergeBearerToken(scope.getBearerToken());
                } else if (i == 2) {
                    mergeBearerTokenWithPartition(scope.getBearerTokenWithPartition());
                }
                m9668mergeUnknownFields(scope.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m9665mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(C().e(), zVar);
                                    this.typeCase_ = 1;
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(D().e(), zVar);
                                    this.typeCase_ = 2;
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

        private Scope(k0.b<?> bVar) {
            super(bVar);
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Scope scope) {
            return DEFAULT_INSTANCE.m9554toBuilder().mergeFrom(scope);
        }

        public static Scope parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Scope) PARSER.l(byteBuffer, zVar);
        }

        public static Scope parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static Scope parseFrom(j jVar) throws n0 {
            return (Scope) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass.ScopeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Scope mo9550getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9552newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m9554toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static Scope parseFrom(j jVar, z zVar) throws n0 {
            return (Scope) PARSER.b(jVar, zVar);
        }

        private Scope() {
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Scope parseFrom(byte[] bArr) throws n0 {
            return (Scope) PARSER.a(bArr);
        }

        public static Scope parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Scope) PARSER.m(bArr, zVar);
        }

        public static Scope parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static Scope parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static Scope parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static Scope parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface ScopeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        Scope.BearerToken getBearerToken();

        Scope.BearerTokenOrBuilder getBearerTokenOrBuilder();

        Scope.BearerTokenWithPartition getBearerTokenWithPartition();

        Scope.BearerTokenWithPartitionOrBuilder getBearerTokenWithPartitionOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo9550getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo9550getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        Scope.TypeCase getTypeCase();

        /* synthetic */ x2 getUnknownFields();

        boolean hasBearerToken();

        boolean hasBearerTokenWithPartition();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase;

        static {
            int[] iArr = new int[Scope.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase = iArr;
            try {
                iArr[Scope.TypeCase.BEARERTOKEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase[Scope.TypeCase.BEARERTOKENWITHPARTITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$ScopeOuterClass$Scope$TypeCase[Scope.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_fieldAccessorTable = new k0.g(bVar, new String[]{"BearerToken", "BearerTokenWithPartition", "Type"});
        q.b bVar2 = (q.b) bVar.n().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerToken_fieldAccessorTable = new k0.g(bVar2, new String[]{"Token"});
        q.b bVar3 = (q.b) bVar.n().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Scope_BearerTokenWithPartition_fieldAccessorTable = new k0.g(bVar3, new String[]{"Token", "Partition", "UserId"});
    }

    private ScopeOuterClass() {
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
