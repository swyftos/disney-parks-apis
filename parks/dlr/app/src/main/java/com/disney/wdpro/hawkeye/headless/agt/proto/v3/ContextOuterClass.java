package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.g2;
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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class ContextOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\rContext.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\u001a\u000eProperty.proto\"W\n\u0007Context\u0012L\n\nproperties\u0018\u0001 \u0003(\u000b28.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Propertyb\u0006proto3"}, new q.h[]{PropertyOuterClass.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_fieldAccessorTable;

    public static final class Context extends k0 implements ContextOrBuilder {
        private static final Context DEFAULT_INSTANCE = new Context();
        private static final y1<Context> PARSER = new a();
        public static final int PROPERTIES_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private List<PropertyOuterClass.Property> properties_;

        class a extends com.google.protobuf.c<Context> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Context j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Context.newBuilder();
                try {
                    builderNewBuilder.m8675mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8654buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8654buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8654buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8654buildPartial());
                }
            }
        }

        public static Context getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return ContextOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8648toBuilder();
        }

        public static Context parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Context parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Context) PARSER.i(byteBuffer);
        }

        public static y1<Context> parser() {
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
            if (!(obj instanceof Context)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Context context = (Context) obj;
            return getPropertiesList().equals(context.getPropertiesList()) && getUnknownFields().equals(context.getUnknownFields());
        }

        public y1<Context> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        public PropertyOuterClass.Property getProperties(int i) {
            return this.properties_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        public int getPropertiesCount() {
            return this.properties_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        public List<PropertyOuterClass.Property> getPropertiesList() {
            return this.properties_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        public PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i) {
            return this.properties_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        public List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList() {
            return this.properties_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.properties_.size(); i2++) {
                iG += m.G(1, this.properties_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getPropertiesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getPropertiesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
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
            return ContextOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_fieldAccessorTable.d(Context.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            for (int i = 0; i < this.properties_.size(); i++) {
                mVar.J0(1, this.properties_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Context();
        }

        public static final class Builder extends k0.b<Builder> implements ContextOrBuilder {
            private int bitField0_;
            private g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> propertiesBuilder_;
            private List<PropertyOuterClass.Property> properties_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.properties_ = new ArrayList(this.properties_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> E() {
                if (this.propertiesBuilder_ == null) {
                    this.propertiesBuilder_ = new g2<>(this.properties_, (this.bitField0_ & 1) != 0, p(), w());
                    this.properties_ = null;
                }
                return this.propertiesBuilder_;
            }

            public static final q.b getDescriptor() {
                return ContextOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_descriptor;
            }

            public Builder addAllProperties(Iterable<? extends PropertyOuterClass.Property> iterable) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.properties_);
                z();
                return this;
            }

            public Builder addProperties(PropertyOuterClass.Property property) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var != null) {
                    g2Var.f(property);
                    return this;
                }
                property.getClass();
                C();
                this.properties_.add(property);
                z();
                return this;
            }

            public PropertyOuterClass.Property.Builder addPropertiesBuilder() {
                return E().d(PropertyOuterClass.Property.getDefaultInstance());
            }

            public Builder clearProperties() {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.properties_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public q.b getDescriptorForType() {
                return ContextOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public PropertyOuterClass.Property getProperties(int i) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                return g2Var == null ? this.properties_.get(i) : g2Var.o(i);
            }

            public PropertyOuterClass.Property.Builder getPropertiesBuilder(int i) {
                return E().l(i);
            }

            public List<PropertyOuterClass.Property.Builder> getPropertiesBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public int getPropertiesCount() {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                return g2Var == null ? this.properties_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public List<PropertyOuterClass.Property> getPropertiesList() {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.properties_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                return g2Var == null ? this.properties_.get(i) : (PropertyOuterClass.PropertyOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList() {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.properties_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return ContextOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_fieldAccessorTable.d(Context.class, Builder.class);
            }

            public Builder removeProperties(int i) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.properties_.remove(i);
                z();
                return this;
            }

            public Builder setProperties(int i, PropertyOuterClass.Property property) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, property);
                    return this;
                }
                property.getClass();
                C();
                this.properties_.set(i, property);
                z();
                return this;
            }

            private Builder() {
                this.properties_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8650addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Context m8652build() throws v2 {
                Context contextM8654buildPartial = m8654buildPartial();
                if (contextM8654buildPartial.isInitialized()) {
                    return contextM8654buildPartial;
                }
                throw com.google.protobuf.a.a.k(contextM8654buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Context m8654buildPartial() {
                Context context = new Context(this);
                int i = this.bitField0_;
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.properties_ = Collections.unmodifiableList(this.properties_);
                        this.bitField0_ &= -2;
                    }
                    context.properties_ = this.properties_;
                } else {
                    context.properties_ = g2Var.g();
                }
                y();
                return context;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8660clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Context mo8644getDefaultInstanceForType() {
                return Context.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8680setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8682setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8684setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public PropertyOuterClass.Property.Builder addPropertiesBuilder(int i) {
                return E().c(i, PropertyOuterClass.Property.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8663clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8678mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.properties_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8658clear() {
                super.clear();
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var == null) {
                    this.properties_ = Collections.EMPTY_LIST;
                } else {
                    this.properties_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addProperties(int i, PropertyOuterClass.Property property) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var == null) {
                    property.getClass();
                    C();
                    this.properties_.add(i, property);
                    z();
                    return this;
                }
                g2Var.e(i, property);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8669clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8673mergeFrom(h1 h1Var) {
                if (h1Var instanceof Context) {
                    return mergeFrom((Context) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setProperties(int i, PropertyOuterClass.Property.Builder builder) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.properties_.set(i, builder.m8870build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m8870build());
                return this;
            }

            public Builder mergeFrom(Context context) {
                if (context == Context.getDefaultInstance()) {
                    return this;
                }
                if (this.propertiesBuilder_ == null) {
                    if (!context.properties_.isEmpty()) {
                        if (this.properties_.isEmpty()) {
                            this.properties_ = context.properties_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.properties_.addAll(context.properties_);
                        }
                        z();
                    }
                } else if (!context.properties_.isEmpty()) {
                    if (this.propertiesBuilder_.u()) {
                        this.propertiesBuilder_.i();
                        this.propertiesBuilder_ = null;
                        this.properties_ = context.properties_;
                        this.bitField0_ &= -2;
                        this.propertiesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.propertiesBuilder_.b(context.properties_);
                    }
                }
                m8678mergeUnknownFields(context.getUnknownFields());
                z();
                return this;
            }

            public Builder addProperties(PropertyOuterClass.Property.Builder builder) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.properties_.add(builder.m8870build());
                    z();
                    return this;
                }
                g2Var.f(builder.m8870build());
                return this;
            }

            public Builder addProperties(int i, PropertyOuterClass.Property.Builder builder) {
                g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.properties_.add(i, builder.m8870build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m8870build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8675mergeFrom(k kVar, z zVar) throws IOException {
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
                                    PropertyOuterClass.Property propertyB = kVar.B(PropertyOuterClass.Property.parser(), zVar);
                                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.properties_.add(propertyB);
                                    } else {
                                        g2Var.f(propertyB);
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

        private Context(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Context context) {
            return DEFAULT_INSTANCE.m8648toBuilder().mergeFrom(context);
        }

        public static Context parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Context) PARSER.l(byteBuffer, zVar);
        }

        public static Context parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Context parseFrom(j jVar) throws n0 {
            return (Context) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.ContextOuterClass.ContextOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Context mo8644getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8646newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8648toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Context() {
            this.memoizedIsInitialized = (byte) -1;
            this.properties_ = Collections.EMPTY_LIST;
        }

        public static Context parseFrom(j jVar, z zVar) throws n0 {
            return (Context) PARSER.b(jVar, zVar);
        }

        public static Context parseFrom(byte[] bArr) throws n0 {
            return (Context) PARSER.a(bArr);
        }

        public static Context parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Context) PARSER.m(bArr, zVar);
        }

        public static Context parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Context parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Context parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Context parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ContextOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8644getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8644getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        PropertyOuterClass.Property getProperties(int i);

        int getPropertiesCount();

        List<PropertyOuterClass.Property> getPropertiesList();

        PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i);

        List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Context_fieldAccessorTable = new k0.g(bVar, new String[]{"Properties"});
        PropertyOuterClass.getDescriptor();
    }

    private ContextOuterClass() {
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
