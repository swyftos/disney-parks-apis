package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class y0<K, V> extends com.google.protobuf.a {
    private final K a;
    private final V b;
    private final c<K, V> c;
    private volatile int d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class c<K, V> extends z0.b<K, V> {
        public final q.b e;
        public final y1<y0<K, V>> f;

        class a extends com.google.protobuf.c<y0<K, V>> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public y0<K, V> j(k kVar, z zVar) throws n0 {
                return new y0<>(c.this, kVar, zVar);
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

        public c(q.b bVar, y0<K, V> y0Var, e3.b bVar2, e3.b bVar3) {
            super(bVar2, ((y0) y0Var).a, bVar3, ((y0) y0Var).b);
            this.e = bVar;
            this.f = new a();
        }
    }

    private void l(q.g gVar) {
        if (gVar.l() == this.c.e) {
            return;
        }
        throw new RuntimeException("Wrong FieldDescriptor \"" + gVar.c() + "\" used in message \"" + this.c.e.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <V> boolean q(c cVar, V v) {
        if (cVar.c.getJavaType() == e3.c.MESSAGE) {
            return ((k1) v).isInitialized();
        }
        return true;
    }

    public static <K, V> y0<K, V> s(q.b bVar, e3.b bVar2, K k, e3.b bVar3, V v) {
        return new y0<>(bVar, bVar2, k, bVar3, v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.n1
    public Map<q.g, Object> getAllFields() {
        TreeMap treeMap = new TreeMap();
        for (q.g gVar : this.c.e.k()) {
            if (hasField(gVar)) {
                treeMap.put(gVar, getField(gVar));
            }
        }
        return Collections.unmodifiableMap(treeMap);
    }

    @Override // com.google.protobuf.n1
    public q.b getDescriptorForType() {
        return this.c.e;
    }

    @Override // com.google.protobuf.n1
    public Object getField(q.g gVar) {
        l(gVar);
        Object objN = gVar.getNumber() == 1 ? n() : p();
        return gVar.w() == q.g.c.ENUM ? gVar.p().i(((Integer) objN).intValue()) : objN;
    }

    @Override // com.google.protobuf.k1
    public y1<y0<K, V>> getParserForType() {
        return this.c.f;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public int getSerializedSize() {
        if (this.d != -1) {
            return this.d;
        }
        int iB = z0.b(this.c, this.a, this.b);
        this.d = iB;
        return iB;
    }

    @Override // com.google.protobuf.n1
    public x2 getUnknownFields() {
        return x2.c();
    }

    @Override // com.google.protobuf.n1
    public boolean hasField(q.g gVar) {
        l(gVar);
        return true;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.l1
    public boolean isInitialized() {
        return q(this.c, this.b);
    }

    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public y0<K, V> getDefaultInstanceForType() {
        c<K, V> cVar = this.c;
        return new y0<>(cVar, cVar.b, cVar.d);
    }

    public K n() {
        return this.a;
    }

    final c<K, V> o() {
        return this.c;
    }

    public V p() {
        return this.b;
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public b<K, V> newBuilderForType() {
        return new b<>(this.c);
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public b<K, V> toBuilder() {
        return new b<>(this.c, this.a, this.b, true, true);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        z0.g(mVar, this.c, this.a, this.b);
    }

    public static class b<K, V> extends com.google.protobuf.a.AbstractC0006a<b<K, V>> {
        private final c<K, V> a;
        private K b;
        private V c;
        private boolean d;
        private boolean e;

        private void r(q.g gVar) {
            if (gVar.l() == this.a.e) {
                return;
            }
            throw new RuntimeException("Wrong FieldDescriptor \"" + gVar.c() + "\" used in message \"" + this.a.e.c());
        }

        public b<K, V> A(K k) {
            this.b = k;
            this.d = true;
            return this;
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b<K, V> setUnknownFields(x2 x2Var) {
            return this;
        }

        public b<K, V> C(V v) {
            this.c = v;
            this.e = true;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.n1
        public Map<q.g, Object> getAllFields() {
            TreeMap treeMap = new TreeMap();
            for (q.g gVar : this.a.e.k()) {
                if (hasField(gVar)) {
                    treeMap.put(gVar, getField(gVar));
                }
            }
            return Collections.unmodifiableMap(treeMap);
        }

        @Override // com.google.protobuf.h1.a, com.google.protobuf.n1
        public q.b getDescriptorForType() {
            return this.a.e;
        }

        @Override // com.google.protobuf.n1
        public Object getField(q.g gVar) {
            r(gVar);
            Object objX = gVar.getNumber() == 1 ? x() : y();
            return gVar.w() == q.g.c.ENUM ? gVar.p().i(((Integer) objX).intValue()) : objX;
        }

        @Override // com.google.protobuf.n1
        public x2 getUnknownFields() {
            return x2.c();
        }

        @Override // com.google.protobuf.n1
        public boolean hasField(q.g gVar) {
            r(gVar);
            return gVar.getNumber() == 1 ? this.d : this.e;
        }

        @Override // com.google.protobuf.l1
        public boolean isInitialized() {
            return y0.q(this.a, this.c);
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b<K, V> addRepeatedField(q.g gVar, Object obj) {
            throw new RuntimeException("There is no repeated field in a map entry message.");
        }

        @Override // com.google.protobuf.h1.a
        public h1.a newBuilderForField(q.g gVar) {
            r(gVar);
            if (gVar.getNumber() == 2 && gVar.s() == q.g.b.MESSAGE) {
                return ((h1) this.c).newBuilderForType();
            }
            throw new RuntimeException("\"" + gVar.c() + "\" is not a message value field.");
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public y0<K, V> build() {
            y0<K, V> y0VarBuildPartial = buildPartial();
            if (y0VarBuildPartial.isInitialized()) {
                return y0VarBuildPartial;
            }
            throw com.google.protobuf.a.AbstractC0006a.k(y0VarBuildPartial);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public y0<K, V> buildPartial() {
            return new y0<>(this.a, this.b, this.c);
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b<K, V> clearField(q.g gVar) {
            r(gVar);
            if (gVar.getNumber() == 1) {
                t();
                return this;
            }
            u();
            return this;
        }

        public b<K, V> t() {
            this.b = this.a.b;
            this.d = false;
            return this;
        }

        public b<K, V> u() {
            this.c = this.a.d;
            this.e = false;
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b<K, V> mo348clone() {
            return new b<>(this.a, this.b, this.c, this.d, this.e);
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public y0<K, V> getDefaultInstanceForType() {
            c<K, V> cVar = this.a;
            return new y0<>(cVar, cVar.b, cVar.d);
        }

        public K x() {
            return this.b;
        }

        public V y() {
            return this.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b<K, V> setField(q.g gVar, Object obj) {
            r(gVar);
            if (obj == null) {
                throw new NullPointerException(gVar.c() + " is null");
            }
            if (gVar.getNumber() == 1) {
                A(obj);
                return this;
            }
            if (gVar.w() == q.g.c.ENUM) {
                obj = Integer.valueOf(((q.f) obj).getNumber());
            } else if (gVar.w() == q.g.c.MESSAGE && !this.a.d.getClass().isInstance(obj)) {
                obj = ((h1) this.a.d).toBuilder().mergeFrom((h1) obj).build();
            }
            C(obj);
            return this;
        }

        private b(c<K, V> cVar) {
            this(cVar, cVar.b, cVar.d, false, false);
        }

        private b(c<K, V> cVar, K k, V v, boolean z, boolean z2) {
            this.a = cVar;
            this.b = k;
            this.c = v;
            this.d = z;
            this.e = z2;
        }
    }

    private y0(q.b bVar, e3.b bVar2, K k, e3.b bVar3, V v) {
        this.d = -1;
        this.a = k;
        this.b = v;
        this.c = new c<>(bVar, this, bVar2, bVar3);
    }

    private y0(c cVar, K k, V v) {
        this.d = -1;
        this.a = k;
        this.b = v;
        this.c = cVar;
    }

    private y0(c<K, V> cVar, k kVar, z zVar) throws n0 {
        this.d = -1;
        try {
            this.c = cVar;
            Map.Entry entryE = z0.e(kVar, cVar, zVar);
            this.a = (K) entryE.getKey();
            this.b = (V) entryE.getValue();
        } catch (n0 e) {
            throw e.k(this);
        } catch (IOException e2) {
            throw new n0(e2).k(this);
        }
    }
}
