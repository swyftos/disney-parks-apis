package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class x2 implements k1 {
    private static final x2 b = new x2(new TreeMap());
    private static final d c = new d();
    private final TreeMap<Integer, c> a;

    public static final class b implements k1.a {
        private TreeMap<Integer, c.a> a = new TreeMap<>();

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b f() {
            return new b();
        }

        private c.a g(int i) {
            if (i == 0) {
                return null;
            }
            c.a aVar = this.a.get(Integer.valueOf(i));
            if (aVar != null) {
                return aVar;
            }
            c.a aVarT = c.t();
            this.a.put(Integer.valueOf(i), aVarT);
            return aVarT;
        }

        public b b(int i, c cVar) {
            if (i > 0) {
                this.a.put(Integer.valueOf(i), c.u(cVar));
                return this;
            }
            throw new IllegalArgumentException(i + " is not a valid field number.");
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public x2 build() {
            if (this.a.isEmpty()) {
                return x2.c();
            }
            TreeMap treeMap = new TreeMap();
            for (Map.Entry<Integer, c.a> entry : this.a.entrySet()) {
                treeMap.put(entry.getKey(), entry.getValue().g());
            }
            return new x2(treeMap);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public x2 buildPartial() {
            return build();
        }

        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public b clone() {
            b bVarG = x2.g();
            for (Map.Entry<Integer, c.a> entry : this.a.entrySet()) {
                bVarG.a.put(entry.getKey(), entry.getValue().clone());
            }
            return bVarG;
        }

        public boolean h(int i) {
            return this.a.containsKey(Integer.valueOf(i));
        }

        public b i(int i, c cVar) {
            if (i <= 0) {
                throw new IllegalArgumentException(i + " is not a valid field number.");
            }
            if (h(i)) {
                g(i).j(cVar);
                return this;
            }
            b(i, cVar);
            return this;
        }

        @Override // com.google.protobuf.l1
        public boolean isInitialized() {
            return true;
        }

        public boolean j(int i, k kVar) throws IOException {
            int iA = e3.a(i);
            int iB = e3.b(i);
            if (iB == 0) {
                g(iA).f(kVar.A());
                return true;
            }
            if (iB == 1) {
                g(iA).c(kVar.w());
                return true;
            }
            if (iB == 2) {
                g(iA).e(kVar.s());
                return true;
            }
            if (iB == 3) {
                b bVarG = x2.g();
                kVar.y(iA, bVarG, x.e());
                g(iA).d(bVarG.build());
                return true;
            }
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw n0.e();
            }
            g(iA).b(kVar.v());
            return true;
        }

        public b k(j jVar) throws n0 {
            try {
                k kVarB = jVar.B();
                l(kVarB);
                kVarB.a(0);
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", e2);
            }
        }

        public b l(k kVar) throws IOException {
            int iL;
            do {
                iL = kVar.L();
                if (iL == 0) {
                    break;
                }
            } while (j(iL, kVar));
            return this;
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(k kVar, z zVar) throws IOException {
            return l(kVar);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(k1 k1Var) {
            if (k1Var instanceof x2) {
                return p((x2) k1Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }

        public b p(x2 x2Var) {
            if (x2Var != x2.c()) {
                for (Map.Entry entry : x2Var.a.entrySet()) {
                    i(((Integer) entry.getKey()).intValue(), (c) entry.getValue());
                }
            }
            return this;
        }

        @Override // com.google.protobuf.k1.a, com.google.protobuf.h1.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public b mergeFrom(byte[] bArr) throws n0 {
            try {
                k kVarM = k.m(bArr);
                l(kVarM);
                kVarM.a(0);
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", e2);
            }
        }

        public b s(int i, int i2) {
            if (i > 0) {
                g(i).f(i2);
                return this;
            }
            throw new IllegalArgumentException(i + " is not a valid field number.");
        }
    }

    public static final class c {
        private static final c f = t().g();
        private List<Long> a;
        private List<Integer> b;
        private List<Long> c;
        private List<j> d;
        private List<x2> e;

        public static final class a {
            private c a = new c();

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static a i() {
                return new a();
            }

            public a b(int i) {
                if (this.a.b == null) {
                    this.a.b = new ArrayList();
                }
                this.a.b.add(Integer.valueOf(i));
                return this;
            }

            public a c(long j) {
                if (this.a.c == null) {
                    this.a.c = new ArrayList();
                }
                this.a.c.add(Long.valueOf(j));
                return this;
            }

            public a d(x2 x2Var) {
                if (this.a.e == null) {
                    this.a.e = new ArrayList();
                }
                this.a.e.add(x2Var);
                return this;
            }

            public a e(j jVar) {
                if (this.a.d == null) {
                    this.a.d = new ArrayList();
                }
                this.a.d.add(jVar);
                return this;
            }

            public a f(long j) {
                if (this.a.a == null) {
                    this.a.a = new ArrayList();
                }
                this.a.a.add(Long.valueOf(j));
                return this;
            }

            public c g() {
                c cVar = new c();
                if (this.a.a == null) {
                    cVar.a = Collections.EMPTY_LIST;
                } else {
                    cVar.a = Collections.unmodifiableList(new ArrayList(this.a.a));
                }
                if (this.a.b == null) {
                    cVar.b = Collections.EMPTY_LIST;
                } else {
                    cVar.b = Collections.unmodifiableList(new ArrayList(this.a.b));
                }
                if (this.a.c == null) {
                    cVar.c = Collections.EMPTY_LIST;
                } else {
                    cVar.c = Collections.unmodifiableList(new ArrayList(this.a.c));
                }
                if (this.a.d == null) {
                    cVar.d = Collections.EMPTY_LIST;
                } else {
                    cVar.d = Collections.unmodifiableList(new ArrayList(this.a.d));
                }
                if (this.a.e == null) {
                    cVar.e = Collections.EMPTY_LIST;
                    return cVar;
                }
                cVar.e = Collections.unmodifiableList(new ArrayList(this.a.e));
                return cVar;
            }

            /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
            public a clone() {
                c cVar = new c();
                if (this.a.a == null) {
                    cVar.a = null;
                } else {
                    cVar.a = new ArrayList(this.a.a);
                }
                if (this.a.b == null) {
                    cVar.b = null;
                } else {
                    cVar.b = new ArrayList(this.a.b);
                }
                if (this.a.c == null) {
                    cVar.c = null;
                } else {
                    cVar.c = new ArrayList(this.a.c);
                }
                if (this.a.d == null) {
                    cVar.d = null;
                } else {
                    cVar.d = new ArrayList(this.a.d);
                }
                if (this.a.e == null) {
                    cVar.e = null;
                } else {
                    cVar.e = new ArrayList(this.a.e);
                }
                a aVar = new a();
                aVar.a = cVar;
                return aVar;
            }

            public a j(c cVar) {
                if (!cVar.a.isEmpty()) {
                    if (this.a.a == null) {
                        this.a.a = new ArrayList();
                    }
                    this.a.a.addAll(cVar.a);
                }
                if (!cVar.b.isEmpty()) {
                    if (this.a.b == null) {
                        this.a.b = new ArrayList();
                    }
                    this.a.b.addAll(cVar.b);
                }
                if (!cVar.c.isEmpty()) {
                    if (this.a.c == null) {
                        this.a.c = new ArrayList();
                    }
                    this.a.c.addAll(cVar.c);
                }
                if (!cVar.d.isEmpty()) {
                    if (this.a.d == null) {
                        this.a.d = new ArrayList();
                    }
                    this.a.d.addAll(cVar.d);
                }
                if (!cVar.e.isEmpty()) {
                    if (this.a.e == null) {
                        this.a.e = new ArrayList();
                    }
                    this.a.e.addAll(cVar.e);
                }
                return this;
            }
        }

        private Object[] o() {
            return new Object[]{this.a, this.b, this.c, this.d, this.e};
        }

        public static a t() {
            return a.i();
        }

        public static a u(c cVar) {
            return t().j(cVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(int i, f3 f3Var) throws IOException {
            if (f3Var.B() != f3.a.DESCENDING) {
                Iterator<j> it = this.d.iterator();
                while (it.hasNext()) {
                    f3Var.b(i, it.next());
                }
            } else {
                List<j> list = this.d;
                ListIterator<j> listIterator = list.listIterator(list.size());
                while (listIterator.hasPrevious()) {
                    f3Var.b(i, listIterator.previous());
                }
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return Arrays.equals(o(), ((c) obj).o());
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(o());
        }

        public List<Integer> l() {
            return this.b;
        }

        public List<Long> m() {
            return this.c;
        }

        public List<x2> n() {
            return this.e;
        }

        public List<j> p() {
            return this.d;
        }

        public int q(int i) {
            Iterator<Long> it = this.a.iterator();
            int iT = 0;
            while (it.hasNext()) {
                iT += m.Z(i, it.next().longValue());
            }
            Iterator<Integer> it2 = this.b.iterator();
            while (it2.hasNext()) {
                iT += m.n(i, it2.next().intValue());
            }
            Iterator<Long> it3 = this.c.iterator();
            while (it3.hasNext()) {
                iT += m.p(i, it3.next().longValue());
            }
            Iterator<j> it4 = this.d.iterator();
            while (it4.hasNext()) {
                iT += m.h(i, it4.next());
            }
            Iterator<x2> it5 = this.e.iterator();
            while (it5.hasNext()) {
                iT += m.t(i, it5.next());
            }
            return iT;
        }

        public int r(int i) {
            Iterator<j> it = this.d.iterator();
            int iL = 0;
            while (it.hasNext()) {
                iL += m.L(i, it.next());
            }
            return iL;
        }

        public List<Long> s() {
            return this.a;
        }

        public void v(int i, m mVar) throws IOException {
            Iterator<j> it = this.d.iterator();
            while (it.hasNext()) {
                mVar.N0(i, it.next());
            }
        }

        public void x(int i, m mVar) throws IOException {
            Iterator<Long> it = this.a.iterator();
            while (it.hasNext()) {
                mVar.b1(i, it.next().longValue());
            }
            Iterator<Integer> it2 = this.b.iterator();
            while (it2.hasNext()) {
                mVar.v0(i, it2.next().intValue());
            }
            Iterator<Long> it3 = this.c.iterator();
            while (it3.hasNext()) {
                mVar.x0(i, it3.next().longValue());
            }
            Iterator<j> it4 = this.d.iterator();
            while (it4.hasNext()) {
                mVar.p0(i, it4.next());
            }
            Iterator<x2> it5 = this.e.iterator();
            while (it5.hasNext()) {
                mVar.B0(i, it5.next());
            }
        }

        void y(int i, f3 f3Var) throws IOException {
            f3Var.H(i, this.a, false);
            f3Var.h(i, this.b, false);
            f3Var.q(i, this.c, false);
            f3Var.u(i, this.d);
            if (f3Var.B() == f3.a.ASCENDING) {
                for (int i2 = 0; i2 < this.e.size(); i2++) {
                    f3Var.p(i);
                    this.e.get(i2).n(f3Var);
                    f3Var.r(i);
                }
                return;
            }
            for (int size = this.e.size() - 1; size >= 0; size--) {
                f3Var.r(i);
                this.e.get(size).n(f3Var);
                f3Var.p(i);
            }
        }

        private c() {
        }
    }

    public static final class d extends com.google.protobuf.c<x2> {
        @Override // com.google.protobuf.y1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public x2 j(k kVar, z zVar) throws n0 {
            b bVarG = x2.g();
            try {
                bVarG.l(kVar);
                return bVarG.buildPartial();
            } catch (n0 e) {
                throw e.k(bVarG.buildPartial());
            } catch (IOException e2) {
                throw new n0(e2).k(bVarG.buildPartial());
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

    public static x2 c() {
        return b;
    }

    public static b g() {
        return b.f();
    }

    public static b h(x2 x2Var) {
        return g().p(x2Var);
    }

    public static x2 j(j jVar) throws n0 {
        return g().k(jVar).build();
    }

    public Map<Integer, c> b() {
        return (Map) this.a.clone();
    }

    @Override // com.google.protobuf.l1
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public x2 getDefaultInstanceForType() {
        return b;
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final d getParserForType() {
        return c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x2) && this.a.equals(((x2) obj).a);
    }

    public int f() {
        int iR = 0;
        for (Map.Entry<Integer, c> entry : this.a.entrySet()) {
            iR += entry.getValue().r(entry.getKey().intValue());
        }
        return iR;
    }

    @Override // com.google.protobuf.k1
    public int getSerializedSize() {
        int iQ = 0;
        if (!this.a.isEmpty()) {
            for (Map.Entry<Integer, c> entry : this.a.entrySet()) {
                iQ += entry.getValue().q(entry.getKey().intValue());
            }
        }
        return iQ;
    }

    public int hashCode() {
        if (this.a.isEmpty()) {
            return 0;
        }
        return this.a.hashCode();
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public b newBuilderForType() {
        return g();
    }

    @Override // com.google.protobuf.l1
    public boolean isInitialized() {
        return true;
    }

    @Override // com.google.protobuf.k1
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public b toBuilder() {
        return g().p(this);
    }

    public void l(m mVar) throws IOException {
        for (Map.Entry<Integer, c> entry : this.a.entrySet()) {
            entry.getValue().v(entry.getKey().intValue(), mVar);
        }
    }

    void m(f3 f3Var) throws IOException {
        if (f3Var.B() == f3.a.DESCENDING) {
            for (Map.Entry<Integer, c> entry : this.a.descendingMap().entrySet()) {
                entry.getValue().w(entry.getKey().intValue(), f3Var);
            }
            return;
        }
        for (Map.Entry<Integer, c> entry2 : this.a.entrySet()) {
            entry2.getValue().w(entry2.getKey().intValue(), f3Var);
        }
    }

    void n(f3 f3Var) throws IOException {
        if (f3Var.B() == f3.a.DESCENDING) {
            for (Map.Entry<Integer, c> entry : this.a.descendingMap().entrySet()) {
                entry.getValue().y(entry.getKey().intValue(), f3Var);
            }
            return;
        }
        for (Map.Entry<Integer, c> entry2 : this.a.entrySet()) {
            entry2.getValue().y(entry2.getKey().intValue(), f3Var);
        }
    }

    @Override // com.google.protobuf.k1
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            m mVarH0 = m.h0(bArr);
            writeTo(mVarH0);
            mVarH0.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    @Override // com.google.protobuf.k1
    public j toByteString() {
        try {
            j.h hVarA = j.A(getSerializedSize());
            writeTo(hVarA.b());
            return hVarA.a();
        } catch (IOException e) {
            throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", e);
        }
    }

    public String toString() {
        return o2.o().k(this);
    }

    @Override // com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        for (Map.Entry<Integer, c> entry : this.a.entrySet()) {
            entry.getValue().x(entry.getKey().intValue(), mVar);
        }
    }

    private x2(TreeMap<Integer, c> treeMap) {
        this.a = treeMap;
    }
}
