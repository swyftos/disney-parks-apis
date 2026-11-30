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
import com.google.protobuf.r2;
import com.google.protobuf.s2;
import com.google.protobuf.t2;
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
public final class PropertyOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000eProperty.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\u001fgoogle/protobuf/timestamp.proto\"¡\u0001\n\bProperty\u0012\u0011\n\tnamespace\u0018\u0001 \u0001(\t\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\r\n\u0005value\u0018\u0003 \u0001(\f\u00120\n\ftimeOfSample\u0018\u0004 \u0001(\u000b2\u001a.google.protobuf.Timestamp\u0012!\n\u0019uncertaintyInMilliseconds\u0018\u0005 \u0001(\u0004\u0012\u0010\n\binstance\u0018\u0006 \u0001(\tb\u0006proto3"}, new q.h[]{t2.a()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_fieldAccessorTable;

    public static final class Property extends k0 implements PropertyOrBuilder {
        public static final int INSTANCE_FIELD_NUMBER = 6;
        public static final int NAMESPACE_FIELD_NUMBER = 1;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int TIMEOFSAMPLE_FIELD_NUMBER = 4;
        public static final int UNCERTAINTYINMILLISECONDS_FIELD_NUMBER = 5;
        public static final int VALUE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile Object instance_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private volatile Object namespace_;
        private r2 timeOfSample_;
        private long uncertaintyInMilliseconds_;
        private j value_;
        private static final Property DEFAULT_INSTANCE = new Property();
        private static final y1<Property> PARSER = new a();

        class a extends com.google.protobuf.c<Property> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Property j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Property.newBuilder();
                try {
                    builderNewBuilder.m8893mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8872buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8872buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8872buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8872buildPartial());
                }
            }
        }

        public static Property getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return PropertyOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8866toBuilder();
        }

        public static Property parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Property parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Property) PARSER.i(byteBuffer);
        }

        public static y1<Property> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Property)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Property property = (Property) obj;
            if (getNamespace().equals(property.getNamespace()) && getName().equals(property.getName()) && getValue().equals(property.getValue()) && hasTimeOfSample() == property.hasTimeOfSample()) {
                return (!hasTimeOfSample() || getTimeOfSample().equals(property.getTimeOfSample())) && getUncertaintyInMilliseconds() == property.getUncertaintyInMilliseconds() && getInstance().equals(property.getInstance()) && getUnknownFields().equals(property.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public String getInstance() {
            Object obj = this.instance_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.instance_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public j getInstanceBytes() {
            Object obj = this.instance_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.instance_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public String getNamespace() {
            Object obj = this.namespace_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((j) obj).M();
            this.namespace_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public j getNamespaceBytes() {
            Object obj = this.namespace_;
            if (!(obj instanceof String)) {
                return (j) obj;
            }
            j jVarQ = j.q((String) obj);
            this.namespace_ = jVarQ;
            return jVarQ;
        }

        public y1<Property> getParserForType() {
            return PARSER;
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
            if (!this.value_.isEmpty()) {
                iL += m.h(3, this.value_);
            }
            if (this.timeOfSample_ != null) {
                iL += m.G(4, getTimeOfSample());
            }
            long j = this.uncertaintyInMilliseconds_;
            if (j != 0) {
                iL += m.Z(5, j);
            }
            if (!k0.v(this.instance_)) {
                iL += k0.l(6, this.instance_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public r2 getTimeOfSample() {
            r2 r2Var = this.timeOfSample_;
            return r2Var == null ? r2.N() : r2Var;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public s2 getTimeOfSampleOrBuilder() {
            return getTimeOfSample();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public long getUncertaintyInMilliseconds() {
            return this.uncertaintyInMilliseconds_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public j getValue() {
            return this.value_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        public boolean hasTimeOfSample() {
            return this.timeOfSample_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getNamespace().hashCode()) * 37) + 2) * 53) + getName().hashCode()) * 37) + 3) * 53) + getValue().hashCode();
            if (hasTimeOfSample()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getTimeOfSample().hashCode();
            }
            int iH = (((((((((iHashCode * 37) + 5) * 53) + m0.h(getUncertaintyInMilliseconds())) * 37) + 6) * 53) + getInstance().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iH;
            return iH;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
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
            return PropertyOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_fieldAccessorTable.d(Property.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.namespace_)) {
                k0.J(mVar, 1, this.namespace_);
            }
            if (!k0.v(this.name_)) {
                k0.J(mVar, 2, this.name_);
            }
            if (!this.value_.isEmpty()) {
                mVar.p0(3, this.value_);
            }
            if (this.timeOfSample_ != null) {
                mVar.J0(4, getTimeOfSample());
            }
            long j = this.uncertaintyInMilliseconds_;
            if (j != 0) {
                mVar.b1(5, j);
            }
            if (!k0.v(this.instance_)) {
                k0.J(mVar, 6, this.instance_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Property();
        }

        public static final class Builder extends k0.b<Builder> implements PropertyOrBuilder {
            private Object instance_;
            private Object name_;
            private Object namespace_;
            private l2<r2, r2.b, s2> timeOfSampleBuilder_;
            private r2 timeOfSample_;
            private long uncertaintyInMilliseconds_;
            private j value_;

            private l2<r2, r2.b, s2> C() {
                if (this.timeOfSampleBuilder_ == null) {
                    this.timeOfSampleBuilder_ = new l2<>(getTimeOfSample(), p(), w());
                    this.timeOfSample_ = null;
                }
                return this.timeOfSampleBuilder_;
            }

            public static final q.b getDescriptor() {
                return PropertyOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_descriptor;
            }

            public Builder clearInstance() {
                this.instance_ = Property.getDefaultInstance().getInstance();
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = Property.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearNamespace() {
                this.namespace_ = Property.getDefaultInstance().getNamespace();
                z();
                return this;
            }

            public Builder clearTimeOfSample() {
                if (this.timeOfSampleBuilder_ == null) {
                    this.timeOfSample_ = null;
                    z();
                    return this;
                }
                this.timeOfSample_ = null;
                this.timeOfSampleBuilder_ = null;
                return this;
            }

            public Builder clearUncertaintyInMilliseconds() {
                this.uncertaintyInMilliseconds_ = 0L;
                z();
                return this;
            }

            public Builder clearValue() {
                this.value_ = Property.getDefaultInstance().getValue();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public q.b getDescriptorForType() {
                return PropertyOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public String getInstance() {
                Object obj = this.instance_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.instance_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public j getInstanceBytes() {
                Object obj = this.instance_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.instance_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public String getNamespace() {
                Object obj = this.namespace_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((j) obj).M();
                this.namespace_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public j getNamespaceBytes() {
                Object obj = this.namespace_;
                if (!(obj instanceof String)) {
                    return (j) obj;
                }
                j jVarQ = j.q((String) obj);
                this.namespace_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public r2 getTimeOfSample() {
                l2<r2, r2.b, s2> l2Var = this.timeOfSampleBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                r2 r2Var = this.timeOfSample_;
                return r2Var == null ? r2.N() : r2Var;
            }

            public r2.b getTimeOfSampleBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public s2 getTimeOfSampleOrBuilder() {
                l2<r2, r2.b, s2> l2Var = this.timeOfSampleBuilder_;
                if (l2Var != null) {
                    return l2Var.g();
                }
                r2 r2Var = this.timeOfSample_;
                return r2Var == null ? r2.N() : r2Var;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public long getUncertaintyInMilliseconds() {
                return this.uncertaintyInMilliseconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public j getValue() {
                return this.value_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public boolean hasTimeOfSample() {
                return (this.timeOfSampleBuilder_ == null && this.timeOfSample_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeTimeOfSample(r2 r2Var) {
                l2<r2, r2.b, s2> l2Var = this.timeOfSampleBuilder_;
                if (l2Var != null) {
                    l2Var.h(r2Var);
                    return this;
                }
                r2 r2Var2 = this.timeOfSample_;
                if (r2Var2 != null) {
                    this.timeOfSample_ = r2.U(r2Var2).P(r2Var).F();
                } else {
                    this.timeOfSample_ = r2Var;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return PropertyOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_fieldAccessorTable.d(Property.class, Builder.class);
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

            public Builder setTimeOfSample(r2 r2Var) {
                l2<r2, r2.b, s2> l2Var = this.timeOfSampleBuilder_;
                if (l2Var != null) {
                    l2Var.j(r2Var);
                    return this;
                }
                r2Var.getClass();
                this.timeOfSample_ = r2Var;
                z();
                return this;
            }

            public Builder setUncertaintyInMilliseconds(long j) {
                this.uncertaintyInMilliseconds_ = j;
                z();
                return this;
            }

            public Builder setValue(j jVar) {
                jVar.getClass();
                this.value_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.namespace_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                this.value_ = j.b;
                this.instance_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8868addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Property m8870build() throws v2 {
                Property propertyM8872buildPartial = m8872buildPartial();
                if (propertyM8872buildPartial.isInitialized()) {
                    return propertyM8872buildPartial;
                }
                throw com.google.protobuf.a.a.k(propertyM8872buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Property m8872buildPartial() {
                Property property = new Property(this);
                property.namespace_ = this.namespace_;
                property.name_ = this.name_;
                property.value_ = this.value_;
                l2<r2, r2.b, s2> l2Var = this.timeOfSampleBuilder_;
                if (l2Var == null) {
                    property.timeOfSample_ = this.timeOfSample_;
                } else {
                    property.timeOfSample_ = l2Var.b();
                }
                property.uncertaintyInMilliseconds_ = this.uncertaintyInMilliseconds_;
                property.instance_ = this.instance_;
                y();
                return property;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8878clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Property mo8862getDefaultInstanceForType() {
                return Property.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8898setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8900setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8902setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8881clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8896mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8876clear() {
                super.clear();
                this.namespace_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                this.value_ = j.b;
                if (this.timeOfSampleBuilder_ == null) {
                    this.timeOfSample_ = null;
                } else {
                    this.timeOfSample_ = null;
                    this.timeOfSampleBuilder_ = null;
                }
                this.uncertaintyInMilliseconds_ = 0L;
                this.instance_ = StringUtils.EMPTY;
                return this;
            }

            public Builder setTimeOfSample(r2.b bVar) {
                l2<r2, r2.b, s2> l2Var = this.timeOfSampleBuilder_;
                if (l2Var == null) {
                    this.timeOfSample_ = bVar.E();
                    z();
                    return this;
                }
                l2Var.j(bVar.E());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8887clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8891mergeFrom(h1 h1Var) {
                if (h1Var instanceof Property) {
                    return mergeFrom((Property) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.namespace_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                this.value_ = j.b;
                this.instance_ = StringUtils.EMPTY;
            }

            public Builder mergeFrom(Property property) {
                if (property == Property.getDefaultInstance()) {
                    return this;
                }
                if (!property.getNamespace().isEmpty()) {
                    this.namespace_ = property.namespace_;
                    z();
                }
                if (!property.getName().isEmpty()) {
                    this.name_ = property.name_;
                    z();
                }
                if (property.getValue() != j.b) {
                    setValue(property.getValue());
                }
                if (property.hasTimeOfSample()) {
                    mergeTimeOfSample(property.getTimeOfSample());
                }
                if (property.getUncertaintyInMilliseconds() != 0) {
                    setUncertaintyInMilliseconds(property.getUncertaintyInMilliseconds());
                }
                if (!property.getInstance().isEmpty()) {
                    this.instance_ = property.instance_;
                    z();
                }
                m8896mergeUnknownFields(property.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8893mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.value_ = kVar.s();
                                } else if (iL == 34) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL == 40) {
                                    this.uncertaintyInMilliseconds_ = kVar.N();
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

        private Property(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Property property) {
            return DEFAULT_INSTANCE.m8866toBuilder().mergeFrom(property);
        }

        public static Property parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Property) PARSER.l(byteBuffer, zVar);
        }

        public static Property parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Property parseFrom(j jVar) throws n0 {
            return (Property) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass.PropertyOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Property mo8862getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8864newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8866toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Property() {
            this.memoizedIsInitialized = (byte) -1;
            this.namespace_ = StringUtils.EMPTY;
            this.name_ = StringUtils.EMPTY;
            this.value_ = j.b;
            this.instance_ = StringUtils.EMPTY;
        }

        public static Property parseFrom(j jVar, z zVar) throws n0 {
            return (Property) PARSER.b(jVar, zVar);
        }

        public static Property parseFrom(byte[] bArr) throws n0 {
            return (Property) PARSER.a(bArr);
        }

        public static Property parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Property) PARSER.m(bArr, zVar);
        }

        public static Property parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Property parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Property parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Property parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface PropertyOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8862getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8862getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getInstance();

        j getInstanceBytes();

        String getName();

        j getNameBytes();

        String getNamespace();

        j getNamespaceBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        r2 getTimeOfSample();

        s2 getTimeOfSampleOrBuilder();

        long getUncertaintyInMilliseconds();

        /* synthetic */ x2 getUnknownFields();

        j getValue();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasTimeOfSample();

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Property_fieldAccessorTable = new k0.g(bVar, new String[]{"Namespace", "Name", "Value", "TimeOfSample", "UncertaintyInMilliseconds", "Instance"});
        t2.a();
    }

    private PropertyOuterClass() {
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
