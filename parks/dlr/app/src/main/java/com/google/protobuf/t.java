package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class t extends k0 implements n1 {
    private static final t c = new t();
    private static final y1<t> d = new a();
    private static final long serialVersionUID = 0;
    private byte b;

    class a extends c<t> {
        a() {
        }

        @Override // com.google.protobuf.y1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public t j(k kVar, z zVar) throws n0 {
            b bVarN = t.N();
            try {
                bVarN.mergeFrom(kVar, zVar);
                return bVarN.buildPartial();
            } catch (n0 e) {
                throw e.k(bVarN.buildPartial());
            } catch (v2 e2) {
                throw e2.a().k(bVarN.buildPartial());
            } catch (IOException e3) {
                throw new n0(e3).k(bVarN.buildPartial());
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

    public static final class b extends k0.b<b> implements n1 {
        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b addRepeatedField(q.g gVar, Object obj) {
            return (b) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public t build() {
            t tVarBuildPartial = buildPartial();
            if (tVarBuildPartial.isInitialized()) {
                return tVarBuildPartial;
            }
            throw com.google.protobuf.a.AbstractC0006a.k(tVarBuildPartial);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public t buildPartial() {
            t tVar = new t(this, null);
            y();
            return tVar;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public b mo352clear() {
            super.mo352clear();
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b clearField(q.g gVar) {
            return (b) super.clearField(gVar);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public b mo353clearOneof(q.l lVar) {
            return (b) super.mo353clearOneof(lVar);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public b mo348clone() {
            return (b) super.mo348clone();
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public t getDefaultInstanceForType() {
            return t.L();
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(k kVar, z zVar) throws IOException {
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

        public b N(t tVar) {
            if (tVar == t.L()) {
                return this;
            }
            mo354mergeUnknownFields(tVar.getUnknownFields());
            z();
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(h1 h1Var) {
            if (h1Var instanceof t) {
                return N((t) h1Var);
            }
            super.mergeFrom(h1Var);
            return this;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public final b mo354mergeUnknownFields(x2 x2Var) {
            return (b) super.mo354mergeUnknownFields(x2Var);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public b setField(q.g gVar, Object obj) {
            return (b) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.k0.b
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public b setRepeatedField(q.g gVar, int i, Object obj) {
            return (b) super.setRepeatedField(gVar, i, obj);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public final b setUnknownFields(x2 x2Var) {
            return (b) super.setUnknownFields(x2Var);
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
        public q.b getDescriptorForType() {
            return u.a;
        }

        @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
        public final boolean isInitialized() {
            return true;
        }

        @Override // com.google.protobuf.k0.b
        protected k0.g r() {
            return u.b.d(t.class, b.class);
        }

        /* synthetic */ b(k0.c cVar, a aVar) {
            this(cVar);
        }

        private b() {
        }

        private b(k0.c cVar) {
            super(cVar);
        }
    }

    /* synthetic */ t(k0.b bVar, a aVar) {
        this(bVar);
    }

    public static t L() {
        return c;
    }

    public static b N() {
        return c.toBuilder();
    }

    public static final q.b getDescriptor() {
        return u.a;
    }

    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public t getDefaultInstanceForType() {
        return c;
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return N();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.protobuf.k0
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b y(k0.c cVar) {
        return new b(cVar, null);
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        a aVar = null;
        return this == c ? new b(aVar) : new b(aVar).N(this);
    }

    @Override // com.google.protobuf.a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t) {
            return getUnknownFields().equals(((t) obj).getUnknownFields());
        }
        return super.equals(obj);
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.k1
    public y1<t> getParserForType() {
        return d;
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int serializedSize = getUnknownFields().getSerializedSize();
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.a
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
    public final boolean isInitialized() {
        byte b2 = this.b;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        this.b = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.k0
    protected k0.g r() {
        return u.b.d(t.class, b.class);
    }

    @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        getUnknownFields().writeTo(mVar);
    }

    @Override // com.google.protobuf.k0
    protected Object z(k0.h hVar) {
        return new t();
    }

    private t(k0.b<?> bVar) {
        super(bVar);
        this.b = (byte) -1;
    }

    private t() {
        this.b = (byte) -1;
    }
}
