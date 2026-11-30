package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class s extends com.google.protobuf.a {
    private final q.b a;
    private final f0<q.g> b;
    private final q.g[] c;
    private final x2 d;
    private int e = -1;

    class a extends com.google.protobuf.c<s> {
        a() {
        }

        @Override // com.google.protobuf.y1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public s j(k kVar, z zVar) throws n0 {
            c cVarP = s.p(s.this.a);
            try {
                cVarP.mergeFrom(kVar, zVar);
                return cVarP.buildPartial();
            } catch (n0 e) {
                throw e.k(cVarP.buildPartial());
            } catch (IOException e2) {
                throw new n0(e2).k(cVarP.buildPartial());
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

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q.g.c.values().length];
            a = iArr;
            try {
                iArr[q.g.c.ENUM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[q.g.c.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static final class c extends com.google.protobuf.a.AbstractC0006a<c> {
        private final q.b a;
        private f0.b<q.g> b;
        private final q.g[] c;
        private x2 d;

        /* synthetic */ c(q.b bVar, a aVar) {
            this(bVar);
        }

        private static h1.a B(Object obj) {
            if (obj instanceof h1.a) {
                return (h1.a) obj;
            }
            if (obj instanceof r0) {
                obj = ((r0) obj).g();
            }
            if (obj instanceof h1) {
                return ((h1) obj).toBuilder();
            }
            throw new IllegalArgumentException(String.format("Cannot convert %s to Message.Builder", obj.getClass()));
        }

        private void C(q.g gVar) {
            if (gVar.l() != this.a) {
                throw new IllegalArgumentException("FieldDescriptor does not match message type.");
            }
        }

        private void E(q.l lVar) {
            if (lVar.j() != this.a) {
                throw new IllegalArgumentException("OneofDescriptor does not match message type.");
            }
        }

        private void F(q.g gVar, Object obj) {
            int i = b.a[gVar.w().ordinal()];
            if (i != 1) {
                if (i == 2 && (obj instanceof h1.a)) {
                    throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(gVar.getNumber()), gVar.getLiteType().getJavaType(), obj.getClass().getName()));
                }
            } else {
                m0.a(obj);
                if (!(obj instanceof q.f)) {
                    throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
                }
            }
        }

        private void G(q.g gVar, Object obj) {
            if (!gVar.isRepeated()) {
                F(gVar, obj);
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                F(gVar, it.next());
            }
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public c setUnknownFields(x2 x2Var) {
            this.d = x2Var;
            return this;
        }

        @Override // com.google.protobuf.n1
        public Map<q.g, Object> getAllFields() {
            return this.b.g();
        }

        @Override // com.google.protobuf.h1.a, com.google.protobuf.n1
        public q.b getDescriptorForType() {
            return this.a;
        }

        @Override // com.google.protobuf.n1
        public Object getField(q.g gVar) {
            C(gVar);
            Object objH = this.b.h(gVar);
            if (objH != null) {
                return objH;
            }
            if (gVar.isRepeated()) {
                return Collections.EMPTY_LIST;
            }
            return gVar.s() == q.g.b.MESSAGE ? s.m(gVar.t()) : gVar.o();
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
        public h1.a getFieldBuilder(q.g gVar) {
            C(gVar);
            if (gVar.A()) {
                throw new UnsupportedOperationException("Nested builder not supported for map fields.");
            }
            if (gVar.s() != q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
            Object objI = this.b.i(gVar);
            h1.a cVar = objI == null ? new c(gVar.t()) : B(objI);
            this.b.u(gVar, cVar);
            return cVar;
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        public q.g getOneofFieldDescriptor(q.l lVar) {
            E(lVar);
            return this.c[lVar.o()];
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        public h1.a getRepeatedFieldBuilder(q.g gVar, int i) {
            C(gVar);
            if (gVar.A()) {
                throw new UnsupportedOperationException("Map fields cannot be repeated");
            }
            if (gVar.s() != q.g.b.MESSAGE) {
                throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
            h1.a aVarB = B(this.b.k(gVar, i));
            this.b.v(gVar, i, aVarB);
            return aVarB;
        }

        @Override // com.google.protobuf.n1
        public x2 getUnknownFields() {
            return this.d;
        }

        @Override // com.google.protobuf.n1
        public boolean hasField(q.g gVar) {
            C(gVar);
            return this.b.m(gVar);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        public boolean hasOneof(q.l lVar) {
            E(lVar);
            return this.c[lVar.o()] != null;
        }

        @Override // com.google.protobuf.l1
        public boolean isInitialized() {
            for (q.g gVar : this.a.k()) {
                if (gVar.D() && !this.b.m(gVar)) {
                    return false;
                }
            }
            return this.b.n();
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public c addRepeatedField(q.g gVar, Object obj) {
            C(gVar);
            F(gVar, obj);
            this.b.a(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public s build() {
            if (isInitialized()) {
                return buildPartial();
            }
            q.b bVar = this.a;
            f0<T> f0VarB = this.b.b();
            q.g[] gVarArr = this.c;
            throw com.google.protobuf.a.AbstractC0006a.k(new s(bVar, f0VarB, (q.g[]) Arrays.copyOf(gVarArr, gVarArr.length), this.d));
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public s buildPartial() {
            if (this.a.p().j0()) {
                for (q.g gVar : this.a.k()) {
                    if (gVar.B() && !this.b.m(gVar)) {
                        if (gVar.s() == q.g.b.MESSAGE) {
                            this.b.u(gVar, s.m(gVar.t()));
                        } else {
                            this.b.u(gVar, gVar.o());
                        }
                    }
                }
            }
            q.b bVar = this.a;
            f0<T> f0VarD = this.b.d();
            q.g[] gVarArr = this.c;
            return new s(bVar, f0VarD, (q.g[]) Arrays.copyOf(gVarArr, gVarArr.length), this.d);
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c mo352clear() {
            this.b = f0.J();
            this.d = x2.c();
            return this;
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public c clearField(q.g gVar) {
            C(gVar);
            q.l lVarK = gVar.k();
            if (lVarK != null) {
                int iO = lVarK.o();
                q.g[] gVarArr = this.c;
                if (gVarArr[iO] == gVar) {
                    gVarArr[iO] = null;
                }
            }
            this.b.e(gVar);
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public c mo353clearOneof(q.l lVar) {
            E(lVar);
            q.g gVar = this.c[lVar.o()];
            if (gVar != null) {
                clearField(gVar);
            }
            return this;
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c mo348clone() {
            c cVar = new c(this.a);
            cVar.b.o(this.b.b());
            cVar.mo354mergeUnknownFields(this.d);
            q.g[] gVarArr = this.c;
            System.arraycopy(gVarArr, 0, cVar.c, 0, gVarArr.length);
            return cVar;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public s getDefaultInstanceForType() {
            return s.m(this.a);
        }

        @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public c mergeFrom(h1 h1Var) {
            if (!(h1Var instanceof s)) {
                return (c) super.mergeFrom(h1Var);
            }
            s sVar = (s) h1Var;
            if (sVar.a != this.a) {
                throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
            this.b.o(sVar.b);
            mo354mergeUnknownFields(sVar.d);
            int i = 0;
            while (true) {
                q.g[] gVarArr = this.c;
                if (i >= gVarArr.length) {
                    return this;
                }
                if (gVarArr[i] == null) {
                    gVarArr[i] = sVar.c[i];
                } else if (sVar.c[i] != null && this.c[i] != sVar.c[i]) {
                    this.b.e(this.c[i]);
                    this.c[i] = sVar.c[i];
                }
                i++;
            }
        }

        @Override // com.google.protobuf.a.AbstractC0006a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public c mo354mergeUnknownFields(x2 x2Var) {
            this.d = x2.h(this.d).p(x2Var).build();
            return this;
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public c newBuilderForField(q.g gVar) {
            C(gVar);
            if (gVar.s() == q.g.b.MESSAGE) {
                return new c(gVar.t());
            }
            throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
        }

        @Override // com.google.protobuf.h1.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public c setField(q.g gVar, Object obj) {
            C(gVar);
            G(gVar, obj);
            q.l lVarK = gVar.k();
            if (lVarK != null) {
                int iO = lVarK.o();
                q.g gVar2 = this.c[iO];
                if (gVar2 != null && gVar2 != gVar) {
                    this.b.e(gVar2);
                }
                this.c[iO] = gVar;
            } else if (!gVar.y() && !gVar.isRepeated() && obj.equals(gVar.o())) {
                this.b.e(gVar);
                return this;
            }
            this.b.u(gVar, obj);
            return this;
        }

        private c(q.b bVar) {
            this.a = bVar;
            this.b = f0.J();
            this.d = x2.c();
            this.c = new q.g[bVar.e().B0()];
        }
    }

    s(q.b bVar, f0<q.g> f0Var, q.g[] gVarArr, x2 x2Var) {
        this.a = bVar;
        this.b = f0Var;
        this.c = gVarArr;
        this.d = x2Var;
    }

    public static s m(q.b bVar) {
        return new s(bVar, f0.p(), new q.g[bVar.e().B0()], x2.c());
    }

    static boolean o(q.b bVar, f0<q.g> f0Var) {
        for (q.g gVar : bVar.k()) {
            if (gVar.D() && !f0Var.y(gVar)) {
                return false;
            }
        }
        return f0Var.B();
    }

    public static c p(q.b bVar) {
        return new c(bVar, null);
    }

    private void s(q.g gVar) {
        if (gVar.l() != this.a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
    }

    private void t(q.l lVar) {
        if (lVar.j() != this.a) {
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
        }
    }

    @Override // com.google.protobuf.n1
    public Map<q.g, Object> getAllFields() {
        return this.b.q();
    }

    @Override // com.google.protobuf.n1
    public q.b getDescriptorForType() {
        return this.a;
    }

    @Override // com.google.protobuf.n1
    public Object getField(q.g gVar) {
        s(gVar);
        Object objR = this.b.r(gVar);
        if (objR != null) {
            return objR;
        }
        if (gVar.isRepeated()) {
            return Collections.EMPTY_LIST;
        }
        return gVar.s() == q.g.b.MESSAGE ? m(gVar.t()) : gVar.o();
    }

    @Override // com.google.protobuf.a
    public q.g getOneofFieldDescriptor(q.l lVar) {
        t(lVar);
        return this.c[lVar.o()];
    }

    @Override // com.google.protobuf.k1
    public y1<s> getParserForType() {
        return new a();
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public int getSerializedSize() {
        int iW;
        int serializedSize;
        int i = this.e;
        if (i != -1) {
            return i;
        }
        if (this.a.p().k0()) {
            iW = this.b.s();
            serializedSize = this.d.f();
        } else {
            iW = this.b.w();
            serializedSize = this.d.getSerializedSize();
        }
        int i2 = iW + serializedSize;
        this.e = i2;
        return i2;
    }

    @Override // com.google.protobuf.n1
    public x2 getUnknownFields() {
        return this.d;
    }

    @Override // com.google.protobuf.n1
    public boolean hasField(q.g gVar) {
        s(gVar);
        return this.b.y(gVar);
    }

    @Override // com.google.protobuf.a
    public boolean hasOneof(q.l lVar) {
        t(lVar);
        return this.c[lVar.o()] != null;
    }

    @Override // com.google.protobuf.a, com.google.protobuf.l1
    public boolean isInitialized() {
        return o(this.a, this.b);
    }

    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public s getDefaultInstanceForType() {
        return m(this.a);
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public c newBuilderForType() {
        return new c(this.a, null);
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public c toBuilder() {
        return newBuilderForType().mergeFrom(this);
    }

    @Override // com.google.protobuf.a, com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        if (this.a.p().k0()) {
            this.b.R(mVar);
            this.d.l(mVar);
        } else {
            this.b.T(mVar);
            this.d.writeTo(mVar);
        }
    }
}
