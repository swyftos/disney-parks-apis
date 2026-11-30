package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class r2 extends k0 implements s2 {
    private static final r2 e = new r2();
    private static final y1<r2> f = new a();
    private static final long serialVersionUID = 0;
    private long b;
    private int c;
    private byte d;

    class a extends c<r2> {
        a() {
        }

        @Override // com.google.protobuf.y1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public r2 j(k kVar, z zVar) throws n0 {
            b bVarT = r2.T();
            try {
                bVarT.mergeFrom(kVar, zVar);
                return bVarT.buildPartial();
            } catch (n0 e) {
                throw e.k(bVarT.buildPartial());
            } catch (v2 e2) {
                throw e2.a().k(bVarT.buildPartial());
            } catch (IOException e3) {
                throw new n0(e3).k(bVarT.buildPartial());
            }
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
            return super.a(bArr);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object b(j jVar, z zVar) throws n0 {
            return super.b(jVar, zVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object c(j jVar) throws n0 {
            return super.c(jVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object d(k kVar) throws n0 {
            return super.d(kVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
            return super.e(inputStream, zVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object f(k kVar, z zVar) throws n0 {
            return super.f(kVar, zVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
            return super.g(inputStream);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
            return super.h(inputStream, zVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
            return super.i(byteBuffer);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
            return super.k(inputStream);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
            return super.l(byteBuffer, zVar);
        }

        @Override // com.google.protobuf.c, com.google.protobuf.y1
        public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
            return super.m(bArr, zVar);
        }
    }

    public static final class b extends k0.b<b> implements s2 {
        private int a;
        private long b;
        private int c;

        /* synthetic */ b(k0.c cVar, a aVar) {
            this(cVar);
        }

        private void G(r2 r2Var) {
            int i = this.a;
            if ((i & 1) != 0) {
                r2Var.b = this.b;
            }
            if ((i & 2) != 0) {
                r2Var.c = this.c;
            }
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b addRepeatedField(q.g gVar, Object obj) {
            return (b) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public r2 build() {
            r2 r2VarBuildPartial = buildPartial();
            if (r2VarBuildPartial.isInitialized()) {
                return r2VarBuildPartial;
            }
            throw com.google.protobuf.a.AbstractC0006a.k(r2VarBuildPartial);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public r2 buildPartial() {
            r2 r2Var = new r2(this, null);
            if (this.a != 0) {
                G(r2Var);
            }
            y();
            return r2Var;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b mo352clear() {
            super.mo352clear();
            this.a = 0;
            this.b = 0L;
            this.c = 0;
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b clearField(q.g gVar) {
            return (b) super.clearField(gVar);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b mo353clearOneof(q.l lVar) {
            return (b) super.mo353clearOneof(lVar);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public b mo348clone() {
            return (b) super.mo348clone();
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public r2 getDefaultInstanceForType() {
            return r2.N();
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(k kVar, z zVar) throws IOException {
            zVar.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int iL = kVar.L();
                        if (iL != 0) {
                            if (iL == 8) {
                                this.b = kVar.A();
                                this.a |= 1;
                            } else if (iL == 16) {
                                this.c = kVar.z();
                                this.a |= 2;
                            } else if (!super.A(kVar, zVar, iL)) {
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

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(h1 h1Var) {
            if (h1Var instanceof r2) {
                return P((r2) h1Var);
            }
            super.mergeFrom(h1Var);
            return this;
        }

        public b P(r2 r2Var) {
            if (r2Var == r2.N()) {
                return this;
            }
            if (r2Var.S() != 0) {
                U(r2Var.S());
            }
            if (r2Var.R() != 0) {
                S(r2Var.R());
            }
            mo354mergeUnknownFields(r2Var.getUnknownFields());
            z();
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public final b mo354mergeUnknownFields(x2 x2Var) {
            return (b) super.mo354mergeUnknownFields(x2Var);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public b setField(q.g gVar, Object obj) {
            return (b) super.setField(gVar, obj);
        }

        public b S(int i) {
            this.c = i;
            this.a |= 2;
            z();
            return this;
        }

        @Override // com.google.protobuf.k0.b
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public b setRepeatedField(q.g gVar, int i, Object obj) {
            return (b) super.setRepeatedField(gVar, i, obj);
        }

        public b U(long j) {
            this.b = j;
            this.a |= 1;
            z();
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public final b setUnknownFields(x2 x2Var) {
            return (b) super.setUnknownFields(x2Var);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
        public q.b getDescriptorForType() {
            return t2.a;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.k0.b
        protected k0.g r() {
            return t2.b.d(r2.class, b.class);
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
        }

        private b(k0.c cVar) {
            super(cVar);
        }
    }

    /* synthetic */ r2(k0.b bVar, a aVar) {
        this(bVar);
    }

    public static r2 N() {
        return e;
    }

    public static b T() {
        return e.toBuilder();
    }

    public static b U(r2 r2Var) {
        return e.toBuilder().P(r2Var);
    }

    public static final q.b getDescriptor() {
        return t2.a;
    }

    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public r2 getDefaultInstanceForType() {
        return e;
    }

    public int R() {
        return this.c;
    }

    public long S() {
        return this.b;
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return T();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k0
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b y(k0.c cVar) {
        return new b(cVar, null);
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        a aVar = null;
        return this == e ? new b(aVar) : new b(aVar).P(this);
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return super.equals(obj);
        }
        r2 r2Var = (r2) obj;
        return S() == r2Var.S() && R() == r2Var.R() && getUnknownFields().equals(r2Var.getUnknownFields());
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.k1
    public y1<r2> getParserForType() {
        return f;
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        long j = this.b;
        int iZ = j != 0 ? m.z(1, j) : 0;
        int i2 = this.c;
        if (i2 != 0) {
            iZ += m.x(2, i2);
        }
        int serializedSize = iZ + getUnknownFields().getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.a
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.h(S())) * 37) + 2) * 53) + R()) * 29) + getUnknownFields().hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
    public final boolean isInitialized() {
        byte b2 = this.d;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        this.d = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.k0
    protected k0.g r() {
        return t2.b.d(r2.class, b.class);
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        long j = this.b;
        if (j != 0) {
            mVar.H0(1, j);
        }
        int i = this.c;
        if (i != 0) {
            mVar.F0(2, i);
        }
        getUnknownFields().writeTo(mVar);
    }

    @Override // com.google.protobuf.k0
    protected Object z(k0.h hVar) {
        return new r2();
    }

    private r2(k0.b<?> bVar) {
        super(bVar);
        this.b = 0L;
        this.c = 0;
        this.d = (byte) -1;
    }

    private r2() {
        this.b = 0L;
        this.c = 0;
        this.d = (byte) -1;
    }
}
