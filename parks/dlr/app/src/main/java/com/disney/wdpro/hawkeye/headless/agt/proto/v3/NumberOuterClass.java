package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.h1;
import com.google.protobuf.j;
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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class NumberOuterClass {
    private static q.h descriptor = q.h.q(new String[]{"\n\fNumber.proto\u0012.com.disney.wdpro.hawkeye.headless.agt.proto.v3\"7\n\u0006Number\u0012\u0010\n\u0006intVal\u0018\u0001 \u0001(\u0012H\u0000\u0012\u0013\n\tdoubleVal\u0018\u0002 \u0001(\u0001H\u0000B\u0006\n\u0004Typeb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_fieldAccessorTable;

    public static final class Number extends k0 implements NumberOrBuilder {
        public static final int DOUBLEVAL_FIELD_NUMBER = 2;
        public static final int INTVAL_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int typeCase_;
        private Object type_;
        private static final Number DEFAULT_INSTANCE = new Number();
        private static final y1<Number> PARSER = new a();

        public enum TypeCase implements m0.c {
            INTVAL(1),
            DOUBLEVAL(2),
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
                    return INTVAL;
                }
                if (i != 2) {
                    return null;
                }
                return DOUBLEVAL;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static TypeCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<Number> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Number j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Number.newBuilder();
                try {
                    builderNewBuilder.m8850mergeFrom(kVar, zVar);
                    return builderNewBuilder.m8829buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m8829buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m8829buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m8829buildPartial());
                }
            }
        }

        public static Number getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return NumberOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m8823toBuilder();
        }

        public static Number parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Number parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Number) PARSER.i(byteBuffer);
        }

        public static y1<Number> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Number)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Number number = (Number) obj;
            if (!getTypeCase().equals(number.getTypeCase())) {
                return false;
            }
            int i = this.typeCase_;
            if (i != 1) {
                if (i == 2 && Double.doubleToLongBits(getDoubleVal()) != Double.doubleToLongBits(number.getDoubleVal())) {
                    return false;
                }
            } else if (getIntVal() != number.getIntVal()) {
                return false;
            }
            return getUnknownFields().equals(number.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        public double getDoubleVal() {
            if (this.typeCase_ == 2) {
                return ((Double) this.type_).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        public long getIntVal() {
            if (this.typeCase_ == 1) {
                return ((Long) this.type_).longValue();
            }
            return 0L;
        }

        public y1<Number> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iS = this.typeCase_ == 1 ? m.S(1, ((Long) this.type_).longValue()) : 0;
            if (this.typeCase_ == 2) {
                iS += m.j(2, ((Double) this.type_).doubleValue());
            }
            int serializedSize = iS + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        public TypeCase getTypeCase() {
            return TypeCase.forNumber(this.typeCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        public boolean hasDoubleVal() {
            return this.typeCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        public boolean hasIntVal() {
            return this.typeCase_ == 1;
        }

        public int hashCode() {
            int i;
            int iH;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            int i3 = this.typeCase_;
            if (i3 != 1) {
                if (i3 == 2) {
                    i = ((iHashCode * 37) + 2) * 53;
                    iH = m0.h(Double.doubleToLongBits(getDoubleVal()));
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }
            i = ((iHashCode * 37) + 1) * 53;
            iH = m0.h(getIntVal());
            iHashCode = i + iH;
            int iHashCode3 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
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
            return NumberOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_fieldAccessorTable.d(Number.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.typeCase_ == 1) {
                mVar.U0(1, ((Long) this.type_).longValue());
            }
            if (this.typeCase_ == 2) {
                mVar.r0(2, ((Double) this.type_).doubleValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Number();
        }

        public static final class Builder extends k0.b<Builder> implements NumberOrBuilder {
            private int typeCase_;
            private Object type_;

            public static final q.b getDescriptor() {
                return NumberOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_descriptor;
            }

            public Builder clearDoubleVal() {
                if (this.typeCase_ == 2) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                    z();
                }
                return this;
            }

            public Builder clearIntVal() {
                if (this.typeCase_ == 1) {
                    this.typeCase_ = 0;
                    this.type_ = null;
                    z();
                }
                return this;
            }

            public Builder clearType() {
                this.typeCase_ = 0;
                this.type_ = null;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public q.b getDescriptorForType() {
                return NumberOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public double getDoubleVal() {
                if (this.typeCase_ == 2) {
                    return ((Double) this.type_).doubleValue();
                }
                return 0.0d;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public long getIntVal() {
                if (this.typeCase_ == 1) {
                    return ((Long) this.type_).longValue();
                }
                return 0L;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public TypeCase getTypeCase() {
                return TypeCase.forNumber(this.typeCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public boolean hasDoubleVal() {
                return this.typeCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public boolean hasIntVal() {
                return this.typeCase_ == 1;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return NumberOuterClass.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_fieldAccessorTable.d(Number.class, Builder.class);
            }

            public Builder setDoubleVal(double d) {
                this.typeCase_ = 2;
                this.type_ = Double.valueOf(d);
                z();
                return this;
            }

            public Builder setIntVal(long j) {
                this.typeCase_ = 1;
                this.type_ = Long.valueOf(j);
                z();
                return this;
            }

            private Builder() {
                this.typeCase_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8825addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Number m8827build() throws v2 {
                Number numberM8829buildPartial = m8829buildPartial();
                if (numberM8829buildPartial.isInitialized()) {
                    return numberM8829buildPartial;
                }
                throw com.google.protobuf.a.a.k(numberM8829buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Number m8829buildPartial() {
                Number number = new Number(this);
                if (this.typeCase_ == 1) {
                    number.type_ = this.type_;
                }
                if (this.typeCase_ == 2) {
                    number.type_ = this.type_;
                }
                number.typeCase_ = this.typeCase_;
                y();
                return number;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8835clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Number mo8819getDefaultInstanceForType() {
                return Number.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8855setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8857setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8859setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8838clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m8853mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.typeCase_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8833clear() {
                super.clear();
                this.typeCase_ = 0;
                this.type_ = null;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8844clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8848mergeFrom(h1 h1Var) {
                if (h1Var instanceof Number) {
                    return mergeFrom((Number) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Number number) {
                if (number == Number.getDefaultInstance()) {
                    return this;
                }
                int i = a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$NumberOuterClass$Number$TypeCase[number.getTypeCase().ordinal()];
                if (i == 1) {
                    setIntVal(number.getIntVal());
                } else if (i == 2) {
                    setDoubleVal(number.getDoubleVal());
                }
                m8853mergeUnknownFields(number.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m8850mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.type_ = Long.valueOf(kVar.I());
                                    this.typeCase_ = 1;
                                } else if (iL != 17) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.type_ = Double.valueOf(kVar.t());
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

        private Number(k0.b<?> bVar) {
            super(bVar);
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Number number) {
            return DEFAULT_INSTANCE.m8823toBuilder().mergeFrom(number);
        }

        public static Number parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Number) PARSER.l(byteBuffer, zVar);
        }

        public static Number parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Number parseFrom(j jVar) throws n0 {
            return (Number) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass.NumberOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Number mo8819getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8821newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m8823toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static Number parseFrom(j jVar, z zVar) throws n0 {
            return (Number) PARSER.b(jVar, zVar);
        }

        private Number() {
            this.typeCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Number parseFrom(byte[] bArr) throws n0 {
            return (Number) PARSER.a(bArr);
        }

        public static Number parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Number) PARSER.m(bArr, zVar);
        }

        public static Number parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Number parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Number parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Number parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface NumberOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo8819getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo8819getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        double getDoubleVal();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        long getIntVal();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        Number.TypeCase getTypeCase();

        /* synthetic */ x2 getUnknownFields();

        boolean hasDoubleVal();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasIntVal();

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$NumberOuterClass$Number$TypeCase;

        static {
            int[] iArr = new int[Number.TypeCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$NumberOuterClass$Number$TypeCase = iArr;
            try {
                iArr[Number.TypeCase.INTVAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$NumberOuterClass$Number$TypeCase[Number.TypeCase.DOUBLEVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$v3$NumberOuterClass$Number$TypeCase[Number.TypeCase.TYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_Number_fieldAccessorTable = new k0.g(bVar, new String[]{"IntVal", "DoubleVal", "Type"});
    }

    private NumberOuterClass() {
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
