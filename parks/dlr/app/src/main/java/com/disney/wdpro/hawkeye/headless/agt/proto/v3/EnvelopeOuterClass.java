package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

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
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class EnvelopeOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000eEnvelope.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\fHeader.proto\u001a\u000eEndpoint.proto\u001a\rContext.proto\"ù\u0001\n\bEnvelope\u0012F\n\u0006header\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Header\u0012J\n\bendpoint\u0018\u0002 \u0001(\u000b28.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Endpoint\u0012\u000f\n\u0007payload\u0018\u0003 \u0001(\f\u0012H\n\u0007context\u0018\u0004 \u0001(\u000b27.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Contextb\u0006proto3"}, new q.h[]{HeaderOuterClass.getDescriptor(), EndpointOuterClass.getDescriptor(), ContextOuterClass.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable;

    public static final class Envelope extends k0 implements EnvelopeOrBuilder {
        public static final int CONTEXT_FIELD_NUMBER = 4;
        public static final int ENDPOINT_FIELD_NUMBER = 2;
        public static final int HEADER_FIELD_NUMBER = 1;
        public static final int PAYLOAD_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private ContextOuterClass.Context context_;
        private EndpointOuterClass.Endpoint endpoint_;
        private HeaderOuterClass.Header header_;
        private byte memoizedIsInitialized;
        private j payload_;
        private static final Envelope DEFAULT_INSTANCE = new Envelope();
        private static final y1<Envelope> PARSER = new a();

        class a extends com.google.protobuf.c<Envelope> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Envelope j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Envelope.newBuilder();
                try {
                    builderNewBuilder.m8761mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8740buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8740buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8740buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8740buildPartial());
                }
            }
        }

        public static Envelope getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8734toBuilder();
        }

        public static Envelope parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Envelope parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Envelope) PARSER.i(byteBuffer);
        }

        public static y1<Envelope> parser() {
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
            if (!(obj instanceof Envelope)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Envelope envelope = (Envelope) obj;
            if (hasHeader() != envelope.hasHeader()) {
                return false;
            }
            if ((hasHeader() && !getHeader().equals(envelope.getHeader())) || hasEndpoint() != envelope.hasEndpoint()) {
                return false;
            }
            if ((!hasEndpoint() || getEndpoint().equals(envelope.getEndpoint())) && getPayload().equals(envelope.getPayload()) && hasContext() == envelope.hasContext()) {
                return (!hasContext() || getContext().equals(envelope.getContext())) && getUnknownFields().equals(envelope.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public ContextOuterClass.Context getContext() {
            ContextOuterClass.Context context = this.context_;
            return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public ContextOuterClass.ContextOrBuilder getContextOrBuilder() {
            return getContext();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public EndpointOuterClass.Endpoint getEndpoint() {
            EndpointOuterClass.Endpoint endpoint = this.endpoint_;
            return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder() {
            return getEndpoint();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public HeaderOuterClass.Header getHeader() {
            HeaderOuterClass.Header header = this.header_;
            return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder() {
            return getHeader();
        }

        public y1<Envelope> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public j getPayload() {
            return this.payload_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.header_ != null ? m.G(1, getHeader()) : 0;
            if (this.endpoint_ != null) {
                iG += m.G(2, getEndpoint());
            }
            if (!this.payload_.isEmpty()) {
                iG += m.h(3, this.payload_);
            }
            if (this.context_ != null) {
                iG += m.G(4, getContext());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public boolean hasContext() {
            return this.context_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public boolean hasEndpoint() {
            return this.endpoint_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        public boolean hasHeader() {
            return this.header_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasHeader()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getHeader().hashCode();
            }
            if (hasEndpoint()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getEndpoint().hashCode();
            }
            int iHashCode2 = (((iHashCode * 37) + 3) * 53) + getPayload().hashCode();
            if (hasContext()) {
                iHashCode2 = (((iHashCode2 * 37) + 4) * 53) + getContext().hashCode();
            }
            int iHashCode3 = (iHashCode2 * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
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
            return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable.d(Envelope.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.header_ != null) {
                mVar.J0(1, getHeader());
            }
            if (this.endpoint_ != null) {
                mVar.J0(2, getEndpoint());
            }
            if (!this.payload_.isEmpty()) {
                mVar.p0(3, this.payload_);
            }
            if (this.context_ != null) {
                mVar.J0(4, getContext());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Envelope();
        }

        public static final class Builder extends k0.b<Builder> implements EnvelopeOrBuilder {
            private l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> contextBuilder_;
            private ContextOuterClass.Context context_;
            private l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> endpointBuilder_;
            private EndpointOuterClass.Endpoint endpoint_;
            private l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> headerBuilder_;
            private HeaderOuterClass.Header header_;
            private j payload_;

            private l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> C() {
                if (this.contextBuilder_ == null) {
                    this.contextBuilder_ = new l2<>(getContext(), p(), w());
                    this.context_ = null;
                }
                return this.contextBuilder_;
            }

            private l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> E() {
                if (this.endpointBuilder_ == null) {
                    this.endpointBuilder_ = new l2<>(getEndpoint(), p(), w());
                    this.endpoint_ = null;
                }
                return this.endpointBuilder_;
            }

            private l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> F() {
                if (this.headerBuilder_ == null) {
                    this.headerBuilder_ = new l2<>(getHeader(), p(), w());
                    this.header_ = null;
                }
                return this.headerBuilder_;
            }

            public static final q.b getDescriptor() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
            }

            public Builder clearContext() {
                if (this.contextBuilder_ == null) {
                    this.context_ = null;
                    z();
                    return this;
                }
                this.context_ = null;
                this.contextBuilder_ = null;
                return this;
            }

            public Builder clearEndpoint() {
                if (this.endpointBuilder_ == null) {
                    this.endpoint_ = null;
                    z();
                    return this;
                }
                this.endpoint_ = null;
                this.endpointBuilder_ = null;
                return this;
            }

            public Builder clearHeader() {
                if (this.headerBuilder_ == null) {
                    this.header_ = null;
                    z();
                    return this;
                }
                this.header_ = null;
                this.headerBuilder_ = null;
                return this;
            }

            public Builder clearPayload() {
                this.payload_ = Envelope.getDefaultInstance().getPayload();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public ContextOuterClass.Context getContext() {
                l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> l2Var = this.contextBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                ContextOuterClass.Context context = this.context_;
                return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
            }

            public ContextOuterClass.Context.Builder getContextBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public ContextOuterClass.ContextOrBuilder getContextOrBuilder() {
                l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> l2Var = this.contextBuilder_;
                if (l2Var != null) {
                    return (ContextOuterClass.ContextOrBuilder) l2Var.g();
                }
                ContextOuterClass.Context context = this.context_;
                return context == null ? ContextOuterClass.Context.getDefaultInstance() : context;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public q.b getDescriptorForType() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public EndpointOuterClass.Endpoint getEndpoint() {
                l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> l2Var = this.endpointBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                EndpointOuterClass.Endpoint endpoint = this.endpoint_;
                return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
            }

            public EndpointOuterClass.Endpoint.Builder getEndpointBuilder() {
                z();
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder() {
                l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> l2Var = this.endpointBuilder_;
                if (l2Var != null) {
                    return (EndpointOuterClass.EndpointOrBuilder) l2Var.g();
                }
                EndpointOuterClass.Endpoint endpoint = this.endpoint_;
                return endpoint == null ? EndpointOuterClass.Endpoint.getDefaultInstance() : endpoint;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public HeaderOuterClass.Header getHeader() {
                l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> l2Var = this.headerBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                HeaderOuterClass.Header header = this.header_;
                return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
            }

            public HeaderOuterClass.Header.Builder getHeaderBuilder() {
                z();
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder() {
                l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> l2Var = this.headerBuilder_;
                if (l2Var != null) {
                    return (HeaderOuterClass.HeaderOrBuilder) l2Var.g();
                }
                HeaderOuterClass.Header header = this.header_;
                return header == null ? HeaderOuterClass.Header.getDefaultInstance() : header;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public j getPayload() {
                return this.payload_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public boolean hasContext() {
                return (this.contextBuilder_ == null && this.context_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public boolean hasEndpoint() {
                return (this.endpointBuilder_ == null && this.endpoint_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public boolean hasHeader() {
                return (this.headerBuilder_ == null && this.header_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeContext(ContextOuterClass.Context context) {
                l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> l2Var = this.contextBuilder_;
                if (l2Var != null) {
                    l2Var.h(context);
                    return this;
                }
                ContextOuterClass.Context context2 = this.context_;
                if (context2 != null) {
                    this.context_ = ContextOuterClass.Context.newBuilder(context2).mergeFrom(context).m8654buildPartial();
                } else {
                    this.context_ = context;
                }
                z();
                return this;
            }

            public Builder mergeEndpoint(EndpointOuterClass.Endpoint endpoint) {
                l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> l2Var = this.endpointBuilder_;
                if (l2Var != null) {
                    l2Var.h(endpoint);
                    return this;
                }
                EndpointOuterClass.Endpoint endpoint2 = this.endpoint_;
                if (endpoint2 != null) {
                    this.endpoint_ = EndpointOuterClass.Endpoint.newBuilder(endpoint2).mergeFrom(endpoint).m8697buildPartial();
                } else {
                    this.endpoint_ = endpoint;
                }
                z();
                return this;
            }

            public Builder mergeHeader(HeaderOuterClass.Header header) {
                l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> l2Var = this.headerBuilder_;
                if (l2Var != null) {
                    l2Var.h(header);
                    return this;
                }
                HeaderOuterClass.Header header2 = this.header_;
                if (header2 != null) {
                    this.header_ = HeaderOuterClass.Header.newBuilder(header2).mergeFrom(header).m8783buildPartial();
                } else {
                    this.header_ = header;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return EnvelopeOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable.d(Envelope.class, Builder.class);
            }

            public Builder setContext(ContextOuterClass.Context context) {
                l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> l2Var = this.contextBuilder_;
                if (l2Var != null) {
                    l2Var.j(context);
                    return this;
                }
                context.getClass();
                this.context_ = context;
                z();
                return this;
            }

            public Builder setEndpoint(EndpointOuterClass.Endpoint endpoint) {
                l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> l2Var = this.endpointBuilder_;
                if (l2Var != null) {
                    l2Var.j(endpoint);
                    return this;
                }
                endpoint.getClass();
                this.endpoint_ = endpoint;
                z();
                return this;
            }

            public Builder setHeader(HeaderOuterClass.Header header) {
                l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> l2Var = this.headerBuilder_;
                if (l2Var != null) {
                    l2Var.j(header);
                    return this;
                }
                header.getClass();
                this.header_ = header;
                z();
                return this;
            }

            public Builder setPayload(j jVar) {
                jVar.getClass();
                this.payload_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.payload_ = j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8736addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Envelope m8738build() throws v2 {
                Envelope envelopeM8740buildPartial = m8740buildPartial();
                if (envelopeM8740buildPartial.isInitialized()) {
                    return envelopeM8740buildPartial;
                }
                throw com.google.protobuf.a.a.k(envelopeM8740buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Envelope m8740buildPartial() {
                Envelope envelope = new Envelope(this);
                l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> l2Var = this.headerBuilder_;
                if (l2Var == null) {
                    envelope.header_ = this.header_;
                } else {
                    envelope.header_ = l2Var.b();
                }
                l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> l2Var2 = this.endpointBuilder_;
                if (l2Var2 == null) {
                    envelope.endpoint_ = this.endpoint_;
                } else {
                    envelope.endpoint_ = l2Var2.b();
                }
                envelope.payload_ = this.payload_;
                l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> l2Var3 = this.contextBuilder_;
                if (l2Var3 == null) {
                    envelope.context_ = this.context_;
                } else {
                    envelope.context_ = l2Var3.b();
                }
                y();
                return envelope;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8746clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Envelope mo8730getDefaultInstanceForType() {
                return Envelope.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8766setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8768setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8770setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8749clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8764mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.payload_ = j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8744clear() {
                super.clear();
                if (this.headerBuilder_ == null) {
                    this.header_ = null;
                } else {
                    this.header_ = null;
                    this.headerBuilder_ = null;
                }
                if (this.endpointBuilder_ == null) {
                    this.endpoint_ = null;
                } else {
                    this.endpoint_ = null;
                    this.endpointBuilder_ = null;
                }
                this.payload_ = j.b;
                if (this.contextBuilder_ == null) {
                    this.context_ = null;
                    return this;
                }
                this.context_ = null;
                this.contextBuilder_ = null;
                return this;
            }

            public Builder setContext(ContextOuterClass.Context.Builder builder) {
                l2<ContextOuterClass.Context, ContextOuterClass.Context.Builder, ContextOuterClass.ContextOrBuilder> l2Var = this.contextBuilder_;
                if (l2Var == null) {
                    this.context_ = builder.m8652build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8652build());
                return this;
            }

            public Builder setEndpoint(EndpointOuterClass.Endpoint.Builder builder) {
                l2<EndpointOuterClass.Endpoint, EndpointOuterClass.Endpoint.Builder, EndpointOuterClass.EndpointOrBuilder> l2Var = this.endpointBuilder_;
                if (l2Var == null) {
                    this.endpoint_ = builder.m8695build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8695build());
                return this;
            }

            public Builder setHeader(HeaderOuterClass.Header.Builder builder) {
                l2<HeaderOuterClass.Header, HeaderOuterClass.Header.Builder, HeaderOuterClass.HeaderOrBuilder> l2Var = this.headerBuilder_;
                if (l2Var == null) {
                    this.header_ = builder.m8781build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8781build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8755clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8759mergeFrom(h1 h1Var) {
                if (h1Var instanceof Envelope) {
                    return mergeFrom((Envelope) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Envelope envelope) {
                if (envelope == Envelope.getDefaultInstance()) {
                    return this;
                }
                if (envelope.hasHeader()) {
                    mergeHeader(envelope.getHeader());
                }
                if (envelope.hasEndpoint()) {
                    mergeEndpoint(envelope.getEndpoint());
                }
                if (envelope.getPayload() != j.b) {
                    setPayload(envelope.getPayload());
                }
                if (envelope.hasContext()) {
                    mergeContext(envelope.getContext());
                }
                m8764mergeUnknownFields(envelope.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8761mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(F().e(), zVar);
                                } else if (iL == 18) {
                                    kVar.C(E().e(), zVar);
                                } else if (iL == 26) {
                                    this.payload_ = kVar.s();
                                } else if (iL != 34) {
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

        private Envelope(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Envelope envelope) {
            return DEFAULT_INSTANCE.m8734toBuilder().mergeFrom(envelope);
        }

        public static Envelope parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Envelope) PARSER.l(byteBuffer, zVar);
        }

        public static Envelope parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Envelope parseFrom(j jVar) throws n0 {
            return (Envelope) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass.EnvelopeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Envelope mo8730getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8732newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8734toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Envelope() {
            this.memoizedIsInitialized = (byte) -1;
            this.payload_ = j.b;
        }

        public static Envelope parseFrom(j jVar, z zVar) throws n0 {
            return (Envelope) PARSER.b(jVar, zVar);
        }

        public static Envelope parseFrom(byte[] bArr) throws n0 {
            return (Envelope) PARSER.a(bArr);
        }

        public static Envelope parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Envelope) PARSER.m(bArr, zVar);
        }

        public static Envelope parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Envelope parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Envelope parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Envelope parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface EnvelopeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        ContextOuterClass.Context getContext();

        ContextOuterClass.ContextOrBuilder getContextOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8730getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8730getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        EndpointOuterClass.Endpoint getEndpoint();

        EndpointOuterClass.EndpointOrBuilder getEndpointOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        HeaderOuterClass.Header getHeader();

        HeaderOuterClass.HeaderOrBuilder getHeaderOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        j getPayload();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasContext();

        boolean hasEndpoint();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasHeader();

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Envelope_fieldAccessorTable = new k0.g(bVar, new String[]{"Header", "Endpoint", "Payload", "Context"});
        HeaderOuterClass.getDescriptor();
        EndpointOuterClass.getDescriptor();
        ContextOuterClass.getDescriptor();
    }

    private EnvelopeOuterClass() {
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
