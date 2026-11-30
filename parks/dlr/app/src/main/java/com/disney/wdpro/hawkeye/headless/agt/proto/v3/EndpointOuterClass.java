package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.a1;
import com.google.protobuf.e3;
import com.google.protobuf.h1;
import com.google.protobuf.j;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
import com.google.protobuf.m;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.q;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y0;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class EndpointOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000eEndpoint.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\u000bScope.proto\"á\u0001\n\bEndpoint\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012D\n\u0005scope\u0018\u0002 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope\u0012T\n\u0006cookie\u0018\u0003 \u0003(\u000b2D.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Endpoint.CookieEntry\u001a-\n\u000bCookieEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001b\u0006proto3"}, new q.h[]{ScopeOuterClass.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable;

    public static final class Endpoint extends k0 implements EndpointOrBuilder {
        public static final int COOKIE_FIELD_NUMBER = 3;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int SCOPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private a1<String, String> cookie_;
        private volatile Object id_;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;
        private static final Endpoint DEFAULT_INSTANCE = new Endpoint();
        private static final y1<Endpoint> PARSER = new a();

        class a extends com.google.protobuf.c<Endpoint> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Endpoint j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Endpoint.newBuilder();
                try {
                    builderNewBuilder.m8718mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8697buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8697buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8697buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8697buildPartial());
                }
            }
        }

        private static final class b {
            static final y0<String, String> defaultEntry;

            static {
                q.b bVar = EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_descriptor;
                e3.b bVar2 = e3.b.STRING;
                defaultEntry = y0.s(bVar, bVar2, StringUtils.EMPTY, bVar2, StringUtils.EMPTY);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a1<String, String> U() {
            a1<String, String> a1Var = this.cookie_;
            return a1Var == null ? a1.k(b.defaultEntry) : a1Var;
        }

        public static Endpoint getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8691toBuilder();
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Endpoint) PARSER.i(byteBuffer);
        }

        public static y1<Endpoint> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public boolean containsCookie(String str) {
            if (str != null) {
                return U().l().containsKey(str);
            }
            throw new NullPointerException("map key");
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Endpoint)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Endpoint endpoint = (Endpoint) obj;
            if (getId().equals(endpoint.getId()) && hasScope() == endpoint.hasScope()) {
                return (!hasScope() || getScope().equals(endpoint.getScope())) && U().equals(endpoint.U()) && getUnknownFields().equals(endpoint.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        @Deprecated
        public Map<String, String> getCookie() {
            return getCookieMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public int getCookieCount() {
            return U().l().size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public Map<String, String> getCookieMap() {
            return U().l();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public String getCookieOrDefault(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map mapL = U().l();
            return mapL.containsKey(str) ? (String) mapL.get(str) : str2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public String getCookieOrThrow(String str) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map mapL = U().l();
            if (mapL.containsKey(str)) {
                return (String) mapL.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.id_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public j getIdBytes() {
            Object obj = this.id_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.id_ = jVarQ;
            return jVarQ;
        }

        public y1<Endpoint> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            return getScope();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.id_) ? k0.l(1, this.id_) : 0;
            if (this.scope_ != null) {
                iL += m.G(2, getScope());
            }
            for (Map.Entry entry : U().l().entrySet()) {
                iL += m.G(3, b.defaultEntry.r().A((String) entry.getKey()).C((String) entry.getValue()).o());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId().hashCode();
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getScope().hashCode();
            }
            if (!U().l().isEmpty()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + U().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable.d(Endpoint.class, Builder.class);
        }

        protected a1 s(int i) {
            if (i == 3) {
                return U();
            }
            throw new RuntimeException("Invalid map field number: " + i);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.id_)) {
                k0.J(mVar, 1, this.id_);
            }
            if (this.scope_ != null) {
                mVar.J0(2, getScope());
            }
            k0.I(mVar, U(), b.defaultEntry, 3);
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Endpoint();
        }

        public static final class Builder extends k0.b<Builder> implements EndpointOrBuilder {
            private int bitField0_;
            private a1<String, String> cookie_;
            private Object id_;
            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> C() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new l2<>(getScope(), p(), w());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
            }

            private a1<String, String> E() {
                a1<String, String> a1Var = this.cookie_;
                return a1Var == null ? a1.k(b.defaultEntry) : a1Var;
            }

            private a1<String, String> F() {
                z();
                if (this.cookie_ == null) {
                    this.cookie_ = a1.q(b.defaultEntry);
                }
                if (!this.cookie_.n()) {
                    this.cookie_ = this.cookie_.j();
                }
                return this.cookie_;
            }

            public static final q.b getDescriptor() {
                return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
            }

            public Builder clearCookie() {
                F().m().clear();
                return this;
            }

            public Builder clearId() {
                this.id_ = Endpoint.getDefaultInstance().getId();
                z();
                return this;
            }

            public Builder clearScope() {
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    z();
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public boolean containsCookie(String str) {
                if (str != null) {
                    return E().l().containsKey(str);
                }
                throw new NullPointerException("map key");
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            @Deprecated
            public Map<String, String> getCookie() {
                return getCookieMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public int getCookieCount() {
                return E().l().size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public Map<String, String> getCookieMap() {
                return E().l();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public String getCookieOrDefault(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map mapL = E().l();
                return mapL.containsKey(str) ? (String) mapL.get(str) : str2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public String getCookieOrThrow(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map mapL = E().l();
                if (mapL.containsKey(str)) {
                    return (String) mapL.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public q.b getDescriptorForType() {
                return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.id_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public j getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.id_ = jVarQ;
                return jVarQ;
            }

            @Deprecated
            public Map<String, String> getMutableCookie() {
                return F().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public ScopeOuterClass.Scope getScope() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) l2Var.g();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public boolean hasScope() {
                return (this.scopeBuilder_ == null && this.scope_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.h(scope);
                    return this;
                }
                ScopeOuterClass.Scope scope2 = this.scope_;
                if (scope2 != null) {
                    this.scope_ = ScopeOuterClass.Scope.newBuilder(scope2).mergeFrom(scope).m9127buildPartial();
                } else {
                    this.scope_ = scope;
                }
                z();
                return this;
            }

            public Builder putAllCookie(Map<String, String> map) {
                F().m().putAll(map);
                return this;
            }

            public Builder putCookie(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                if (str2 == null) {
                    throw new NullPointerException("map value");
                }
                F().m().put(str, str2);
                return this;
            }

            protected k0.g r() {
                return EndpointOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable.d(Endpoint.class, Builder.class);
            }

            public Builder removeCookie(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                F().m().remove(str);
                return this;
            }

            protected a1 s(int i) {
                if (i == 3) {
                    return E();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                z();
                return this;
            }

            public Builder setIdBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.id_ = jVar;
                z();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.j(scope);
                    return this;
                }
                scope.getClass();
                this.scope_ = scope;
                z();
                return this;
            }

            protected a1 u(int i) {
                if (i == 3) {
                    return F();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            private Builder() {
                this.id_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8693addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint m8695build() throws v2 {
                Endpoint endpointM8697buildPartial = m8697buildPartial();
                if (endpointM8697buildPartial.isInitialized()) {
                    return endpointM8697buildPartial;
                }
                throw com.google.protobuf.a.a.k(endpointM8697buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint m8697buildPartial() {
                Endpoint endpoint = new Endpoint(this);
                endpoint.id_ = this.id_;
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    endpoint.scope_ = this.scope_;
                } else {
                    endpoint.scope_ = l2Var.b();
                }
                endpoint.cookie_ = E();
                endpoint.cookie_.o();
                y();
                return endpoint;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8703clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint mo8687getDefaultInstanceForType() {
                return Endpoint.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8723setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8725setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8727setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8706clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8721mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.id_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8701clear() {
                super.clear();
                this.id_ = StringUtils.EMPTY;
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                } else {
                    this.scope_ = null;
                    this.scopeBuilder_ = null;
                }
                F().e();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    this.scope_ = builder.m9125build();
                    z();
                    return this;
                }
                l2Var.j(builder.m9125build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8712clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8716mergeFrom(h1 h1Var) {
                if (h1Var instanceof Endpoint) {
                    return mergeFrom((Endpoint) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Endpoint endpoint) {
                if (endpoint == Endpoint.getDefaultInstance()) {
                    return this;
                }
                if (!endpoint.getId().isEmpty()) {
                    this.id_ = endpoint.id_;
                    z();
                }
                if (endpoint.hasScope()) {
                    mergeScope(endpoint.getScope());
                }
                F().p(endpoint.U());
                m8721mergeUnknownFields(endpoint.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8718mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.id_ = kVar.K();
                                } else if (iL == 18) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL != 26) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    y0 y0VarB = kVar.B(b.defaultEntry.getParserForType(), zVar);
                                    F().m().put((String) y0VarB.n(), (String) y0VarB.p());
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

        private Endpoint(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Endpoint endpoint) {
            return DEFAULT_INSTANCE.m8691toBuilder().mergeFrom(endpoint);
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Endpoint) PARSER.l(byteBuffer, zVar);
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Endpoint parseFrom(j jVar) throws n0 {
            return (Endpoint) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EndpointOuterClass.EndpointOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Endpoint mo8687getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8689newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8691toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Endpoint() {
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = StringUtils.EMPTY;
        }

        public static Endpoint parseFrom(j jVar, z zVar) throws n0 {
            return (Endpoint) PARSER.b(jVar, zVar);
        }

        public static Endpoint parseFrom(byte[] bArr) throws n0 {
            return (Endpoint) PARSER.a(bArr);
        }

        public static Endpoint parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Endpoint) PARSER.m(bArr, zVar);
        }

        public static Endpoint parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Endpoint parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Endpoint parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Endpoint parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface EndpointOrBuilder extends n1 {
        boolean containsCookie(String str);

        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        @Deprecated
        Map<String, String> getCookie();

        int getCookieCount();

        Map<String, String> getCookieMap();

        String getCookieOrDefault(String str, String str2);

        String getCookieOrThrow(String str);

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8687getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8687getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        String getId();

        j getIdBytes();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasScope();

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_fieldAccessorTable = new k0.g(bVar, new String[]{"Id", "Scope", "Cookie"});
        q.b bVar2 = (q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Endpoint_CookieEntry_fieldAccessorTable = new k0.g(bVar2, new String[]{"Key", "Value"});
        ScopeOuterClass.getDescriptor();
    }

    private EndpointOuterClass() {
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
