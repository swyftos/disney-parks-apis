package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.h1;
import com.google.protobuf.j;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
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
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class HeaderOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\fHeader.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\"\u0080\u0001\n\u0006Header\u0012\u0011\n\tnamespace\u0018\u0001 \u0001(\t\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\u0011\n\tmessageId\u0018\u0003 \u0001(\t\u0012\u0018\n\u0010correlationToken\u0018\u0004 \u0001(\t\u0012\u0016\n\u000epayloadVersion\u0018\u0005 \u0001(\t\u0012\u0010\n\binstance\u0018\u0006 \u0001(\tb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_fieldAccessorTable;

    public static final class Header extends k0 implements HeaderOrBuilder {
        public static final int CORRELATIONTOKEN_FIELD_NUMBER = 4;
        public static final int INSTANCE_FIELD_NUMBER = 6;
        public static final int MESSAGEID_FIELD_NUMBER = 3;
        public static final int NAMESPACE_FIELD_NUMBER = 1;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int PAYLOADVERSION_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private volatile Object correlationToken_;
        private volatile Object instance_;
        private byte memoizedIsInitialized;
        private volatile Object messageId_;
        private volatile Object name_;
        private volatile Object namespace_;
        private volatile Object payloadVersion_;
        private static final Header DEFAULT_INSTANCE = new Header();
        private static final y1<Header> PARSER = new a();

        class a extends com.google.protobuf.c<Header> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Header j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Header.newBuilder();
                try {
                    builderNewBuilder.m8804mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8783buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8783buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8783buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8783buildPartial());
                }
            }
        }

        public static Header getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return HeaderOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8777toBuilder();
        }

        public static Header parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Header parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Header) PARSER.i(byteBuffer);
        }

        public static y1<Header> parser() {
            return PARSER;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Header header = (Header) obj;
            return getNamespace().equals(header.getNamespace()) && getName().equals(header.getName()) && getMessageId().equals(header.getMessageId()) && getCorrelationToken().equals(header.getCorrelationToken()) && getPayloadVersion().equals(header.getPayloadVersion()) && getInstance().equals(header.getInstance()) && getUnknownFields().equals(header.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public String getCorrelationToken() {
            Object obj = this.correlationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.correlationToken_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public j getCorrelationTokenBytes() {
            Object obj = this.correlationToken_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.correlationToken_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public String getInstance() {
            Object obj = this.instance_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.instance_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public j getInstanceBytes() {
            Object obj = this.instance_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.instance_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public String getMessageId() {
            Object obj = this.messageId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.messageId_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public j getMessageIdBytes() {
            Object obj = this.messageId_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.messageId_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public String getNamespace() {
            Object obj = this.namespace_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.namespace_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public j getNamespaceBytes() {
            Object obj = this.namespace_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.namespace_ = jVarQ;
            return jVarQ;
        }

        public y1<Header> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public String getPayloadVersion() {
            Object obj = this.payloadVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.payloadVersion_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public j getPayloadVersionBytes() {
            Object obj = this.payloadVersion_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.payloadVersion_ = jVarQ;
            return jVarQ;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.namespace_) ? k0.l(1, this.namespace_) : 0;
            if (!k0.v(this.name_)) {
                iL += k0.l(2, this.name_);
            }
            if (!k0.v(this.messageId_)) {
                iL += k0.l(3, this.messageId_);
            }
            if (!k0.v(this.correlationToken_)) {
                iL += k0.l(4, this.correlationToken_);
            }
            if (!k0.v(this.payloadVersion_)) {
                iL += k0.l(5, this.payloadVersion_);
            }
            if (!k0.v(this.instance_)) {
                iL += k0.l(6, this.instance_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getNamespace().hashCode()) * 37) + 2) * 53) + getName().hashCode()) * 37) + 3) * 53) + getMessageId().hashCode()) * 37) + 4) * 53) + getCorrelationToken().hashCode()) * 37) + 5) * 53) + getPayloadVersion().hashCode()) * 37) + 6) * 53) + getInstance().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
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
            return HeaderOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_fieldAccessorTable.d(Header.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.namespace_)) {
                k0.J(mVar, 1, this.namespace_);
            }
            if (!k0.v(this.name_)) {
                k0.J(mVar, 2, this.name_);
            }
            if (!k0.v(this.messageId_)) {
                k0.J(mVar, 3, this.messageId_);
            }
            if (!k0.v(this.correlationToken_)) {
                k0.J(mVar, 4, this.correlationToken_);
            }
            if (!k0.v(this.payloadVersion_)) {
                k0.J(mVar, 5, this.payloadVersion_);
            }
            if (!k0.v(this.instance_)) {
                k0.J(mVar, 6, this.instance_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Header();
        }

        public static final class Builder extends k0.b<Builder> implements HeaderOrBuilder {
            private Object correlationToken_;
            private Object instance_;
            private Object messageId_;
            private Object name_;
            private Object namespace_;
            private Object payloadVersion_;

            public static final q.b getDescriptor() {
                return HeaderOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_descriptor;
            }

            public Builder clearCorrelationToken() {
                this.correlationToken_ = Header.getDefaultInstance().getCorrelationToken();
                z();
                return this;
            }

            public Builder clearInstance() {
                this.instance_ = Header.getDefaultInstance().getInstance();
                z();
                return this;
            }

            public Builder clearMessageId() {
                this.messageId_ = Header.getDefaultInstance().getMessageId();
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = Header.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearNamespace() {
                this.namespace_ = Header.getDefaultInstance().getNamespace();
                z();
                return this;
            }

            public Builder clearPayloadVersion() {
                this.payloadVersion_ = Header.getDefaultInstance().getPayloadVersion();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public String getCorrelationToken() {
                Object obj = this.correlationToken_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.correlationToken_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public j getCorrelationTokenBytes() {
                Object obj = this.correlationToken_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.correlationToken_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public q.b getDescriptorForType() {
                return HeaderOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public String getInstance() {
                Object obj = this.instance_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.instance_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public j getInstanceBytes() {
                Object obj = this.instance_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.instance_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public String getMessageId() {
                Object obj = this.messageId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.messageId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public j getMessageIdBytes() {
                Object obj = this.messageId_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.messageId_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public String getNamespace() {
                Object obj = this.namespace_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.namespace_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public j getNamespaceBytes() {
                Object obj = this.namespace_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.namespace_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public String getPayloadVersion() {
                Object obj = this.payloadVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.payloadVersion_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public j getPayloadVersionBytes() {
                Object obj = this.payloadVersion_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.payloadVersion_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return HeaderOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_fieldAccessorTable.d(Header.class, Builder.class);
            }

            public Builder setCorrelationToken(String str) {
                str.getClass();
                this.correlationToken_ = str;
                z();
                return this;
            }

            public Builder setCorrelationTokenBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.correlationToken_ = jVar;
                z();
                return this;
            }

            public Builder setInstance(String str) {
                str.getClass();
                this.instance_ = str;
                z();
                return this;
            }

            public Builder setInstanceBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.instance_ = jVar;
                z();
                return this;
            }

            public Builder setMessageId(String str) {
                str.getClass();
                this.messageId_ = str;
                z();
                return this;
            }

            public Builder setMessageIdBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.messageId_ = jVar;
                z();
                return this;
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                z();
                return this;
            }

            public Builder setNameBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.name_ = jVar;
                z();
                return this;
            }

            public Builder setNamespace(String str) {
                str.getClass();
                this.namespace_ = str;
                z();
                return this;
            }

            public Builder setNamespaceBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.namespace_ = jVar;
                z();
                return this;
            }

            public Builder setPayloadVersion(String str) {
                str.getClass();
                this.payloadVersion_ = str;
                z();
                return this;
            }

            public Builder setPayloadVersionBytes(j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.payloadVersion_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.namespace_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                this.messageId_ = StringUtils.EMPTY;
                this.correlationToken_ = StringUtils.EMPTY;
                this.payloadVersion_ = StringUtils.EMPTY;
                this.instance_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8779addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Header m8781build() throws v2 {
                Header headerM8783buildPartial = m8783buildPartial();
                if (headerM8783buildPartial.isInitialized()) {
                    return headerM8783buildPartial;
                }
                throw com.google.protobuf.a.a.k(headerM8783buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Header m8783buildPartial() {
                Header header = new Header(this);
                header.namespace_ = this.namespace_;
                header.name_ = this.name_;
                header.messageId_ = this.messageId_;
                header.correlationToken_ = this.correlationToken_;
                header.payloadVersion_ = this.payloadVersion_;
                header.instance_ = this.instance_;
                y();
                return header;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8789clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Header mo8773getDefaultInstanceForType() {
                return Header.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8809setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8811setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8813setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8792clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8807mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8787clear() {
                super.clear();
                this.namespace_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                this.messageId_ = StringUtils.EMPTY;
                this.correlationToken_ = StringUtils.EMPTY;
                this.payloadVersion_ = StringUtils.EMPTY;
                this.instance_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8798clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8802mergeFrom(h1 h1Var) {
                if (h1Var instanceof Header) {
                    return mergeFrom((Header) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.namespace_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                this.messageId_ = StringUtils.EMPTY;
                this.correlationToken_ = StringUtils.EMPTY;
                this.payloadVersion_ = StringUtils.EMPTY;
                this.instance_ = StringUtils.EMPTY;
            }

            public Builder mergeFrom(Header header) {
                if (header == Header.getDefaultInstance()) {
                    return this;
                }
                if (!header.getNamespace().isEmpty()) {
                    this.namespace_ = header.namespace_;
                    z();
                }
                if (!header.getName().isEmpty()) {
                    this.name_ = header.name_;
                    z();
                }
                if (!header.getMessageId().isEmpty()) {
                    this.messageId_ = header.messageId_;
                    z();
                }
                if (!header.getCorrelationToken().isEmpty()) {
                    this.correlationToken_ = header.correlationToken_;
                    z();
                }
                if (!header.getPayloadVersion().isEmpty()) {
                    this.payloadVersion_ = header.payloadVersion_;
                    z();
                }
                if (!header.getInstance().isEmpty()) {
                    this.instance_ = header.instance_;
                    z();
                }
                m8807mergeUnknownFields(header.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8804mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.namespace_ = kVar.K();
                                } else if (iL == 18) {
                                    this.name_ = kVar.K();
                                } else if (iL == 26) {
                                    this.messageId_ = kVar.K();
                                } else if (iL == 34) {
                                    this.correlationToken_ = kVar.K();
                                } else if (iL == 42) {
                                    this.payloadVersion_ = kVar.K();
                                } else if (iL != 50) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.instance_ = kVar.K();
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

        private Header(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Header header) {
            return DEFAULT_INSTANCE.m8777toBuilder().mergeFrom(header);
        }

        public static Header parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Header) PARSER.l(byteBuffer, zVar);
        }

        public static Header parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Header parseFrom(j jVar) throws n0 {
            return (Header) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass.HeaderOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Header mo8773getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8775newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8777toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Header() {
            this.memoizedIsInitialized = (byte) -1;
            this.namespace_ = StringUtils.EMPTY;
            this.name_ = StringUtils.EMPTY;
            this.messageId_ = StringUtils.EMPTY;
            this.correlationToken_ = StringUtils.EMPTY;
            this.payloadVersion_ = StringUtils.EMPTY;
            this.instance_ = StringUtils.EMPTY;
        }

        public static Header parseFrom(j jVar, z zVar) throws n0 {
            return (Header) PARSER.b(jVar, zVar);
        }

        public static Header parseFrom(byte[] bArr) throws n0 {
            return (Header) PARSER.a(bArr);
        }

        public static Header parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Header) PARSER.m(bArr, zVar);
        }

        public static Header parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Header parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Header parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Header parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface HeaderOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getCorrelationToken();

        j getCorrelationTokenBytes();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8773getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8773getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getInstance();

        j getInstanceBytes();

        String getMessageId();

        j getMessageIdBytes();

        String getName();

        j getNameBytes();

        String getNamespace();

        j getNamespaceBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        String getPayloadVersion();

        j getPayloadVersionBytes();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Header_fieldAccessorTable = new k0.g(bVar, new String[]{"Namespace", "Name", "MessageId", "CorrelationToken", "PayloadVersion", "Instance"});
    }

    private HeaderOuterClass() {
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
