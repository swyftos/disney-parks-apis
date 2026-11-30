package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class o1 {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[q.g.c.values().length];
            a = iArr;
            try {
                iArr[q.g.c.GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[q.g.c.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[q.g.c.ENUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static class b implements d {
        private final h1.a a;
        private boolean b = true;

        public b(h1.a aVar) {
            this.a = aVar;
        }

        private h1.a i(q.g gVar) {
            if (!this.b) {
                return null;
            }
            try {
                return this.a.getFieldBuilder(gVar);
            } catch (UnsupportedOperationException unused) {
                this.b = false;
                return null;
            }
        }

        private h1.a j(q.g gVar, h1 h1Var) {
            return h1Var != null ? h1Var.newBuilderForType() : this.a.newBuilderForField(gVar);
        }

        @Override // com.google.protobuf.o1.d
        public x.b a(x xVar, q.b bVar, int i) {
            return xVar.d(bVar, i);
        }

        @Override // com.google.protobuf.o1.d
        public d addRepeatedField(q.g gVar, Object obj) {
            if (obj instanceof k1.a) {
                obj = ((k1.a) obj).buildPartial();
            }
            this.a.addRepeatedField(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.o1.d
        public e3.d b(q.g gVar) {
            if (gVar.F()) {
                return e3.d.STRICT;
            }
            gVar.isRepeated();
            return e3.d.LOOSE;
        }

        @Override // com.google.protobuf.o1.d
        public Object c(j jVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            h1 h1Var2;
            h1.a aVarNewBuilderForType = h1Var != null ? h1Var.newBuilderForType() : this.a.newBuilderForField(gVar);
            if (!gVar.isRepeated() && (h1Var2 = (h1) h(gVar)) != null) {
                aVarNewBuilderForType.mergeFrom(h1Var2);
            }
            aVarNewBuilderForType.mergeFrom(jVar, zVar);
            return aVarNewBuilderForType.buildPartial();
        }

        @Override // com.google.protobuf.o1.d
        public Object d(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            h1 h1Var2;
            h1.a aVarNewBuilderForType = h1Var != null ? h1Var.newBuilderForType() : this.a.newBuilderForField(gVar);
            if (!gVar.isRepeated() && (h1Var2 = (h1) h(gVar)) != null) {
                aVarNewBuilderForType.mergeFrom(h1Var2);
            }
            kVar.C(aVarNewBuilderForType, zVar);
            return aVarNewBuilderForType.buildPartial();
        }

        @Override // com.google.protobuf.o1.d
        public d.a e() {
            return d.a.MESSAGE;
        }

        @Override // com.google.protobuf.o1.d
        public void f(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            h1.a aVarJ;
            if (gVar.isRepeated()) {
                h1.a aVarJ2 = j(gVar, h1Var);
                kVar.C(aVarJ2, zVar);
                addRepeatedField(gVar, aVarJ2.buildPartial());
                return;
            }
            if (hasField(gVar)) {
                h1.a aVarI = i(gVar);
                if (aVarI != null) {
                    kVar.C(aVarI, zVar);
                    return;
                } else {
                    aVarJ = j(gVar, h1Var);
                    aVarJ.mergeFrom((h1) h(gVar));
                }
            } else {
                aVarJ = j(gVar, h1Var);
            }
            kVar.C(aVarJ, zVar);
            setField(gVar, aVarJ.buildPartial());
        }

        @Override // com.google.protobuf.o1.d
        public void g(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            h1.a aVarJ;
            if (gVar.isRepeated()) {
                h1.a aVarJ2 = j(gVar, h1Var);
                kVar.y(gVar.getNumber(), aVarJ2, zVar);
                addRepeatedField(gVar, aVarJ2.buildPartial());
                return;
            }
            if (hasField(gVar)) {
                h1.a aVarI = i(gVar);
                if (aVarI != null) {
                    kVar.y(gVar.getNumber(), aVarI, zVar);
                    return;
                } else {
                    aVarJ = j(gVar, h1Var);
                    aVarJ.mergeFrom((h1) h(gVar));
                }
            } else {
                aVarJ = j(gVar, h1Var);
            }
            kVar.y(gVar.getNumber(), aVarJ, zVar);
            setField(gVar, aVarJ.buildPartial());
        }

        public Object h(q.g gVar) {
            return this.a.getField(gVar);
        }

        @Override // com.google.protobuf.o1.d
        public boolean hasField(q.g gVar) {
            return this.a.hasField(gVar);
        }

        @Override // com.google.protobuf.o1.d
        public d setField(q.g gVar, Object obj) {
            if (gVar.isRepeated() || !(obj instanceof k1.a)) {
                this.a.setField(gVar, obj);
                return this;
            }
            if (obj != i(gVar)) {
                this.a.setField(gVar, ((k1.a) obj).buildPartial());
            }
            return this;
        }
    }

    static class c implements d {
        private final f0.b<q.g> a;

        c(f0.b<q.g> bVar) {
            this.a = bVar;
        }

        @Override // com.google.protobuf.o1.d
        public x.b a(x xVar, q.b bVar, int i) {
            return xVar.d(bVar, i);
        }

        @Override // com.google.protobuf.o1.d
        public d addRepeatedField(q.g gVar, Object obj) {
            this.a.a(gVar, obj);
            return this;
        }

        @Override // com.google.protobuf.o1.d
        public e3.d b(q.g gVar) {
            return gVar.F() ? e3.d.STRICT : e3.d.LOOSE;
        }

        @Override // com.google.protobuf.o1.d
        public Object c(j jVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            h1 h1Var2;
            h1.a aVarNewBuilderForType = h1Var.newBuilderForType();
            if (!gVar.isRepeated() && (h1Var2 = (h1) h(gVar)) != null) {
                aVarNewBuilderForType.mergeFrom(h1Var2);
            }
            aVarNewBuilderForType.mergeFrom(jVar, zVar);
            return aVarNewBuilderForType.buildPartial();
        }

        @Override // com.google.protobuf.o1.d
        public Object d(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            h1 h1Var2;
            h1.a aVarNewBuilderForType = h1Var.newBuilderForType();
            if (!gVar.isRepeated() && (h1Var2 = (h1) h(gVar)) != null) {
                aVarNewBuilderForType.mergeFrom(h1Var2);
            }
            kVar.C(aVarNewBuilderForType, zVar);
            return aVarNewBuilderForType.buildPartial();
        }

        @Override // com.google.protobuf.o1.d
        public d.a e() {
            return d.a.EXTENSION_SET;
        }

        @Override // com.google.protobuf.o1.d
        public void f(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            k1.a builder;
            if (gVar.isRepeated()) {
                h1.a aVarNewBuilderForType = h1Var.newBuilderForType();
                kVar.C(aVarNewBuilderForType, zVar);
                addRepeatedField(gVar, aVarNewBuilderForType.buildPartial());
            } else if (!hasField(gVar)) {
                h1.a aVarNewBuilderForType2 = h1Var.newBuilderForType();
                kVar.C(aVarNewBuilderForType2, zVar);
                setField(gVar, aVarNewBuilderForType2);
            } else {
                Object objI = this.a.i(gVar);
                if (objI instanceof k1.a) {
                    builder = (k1.a) objI;
                } else {
                    builder = ((k1) objI).toBuilder();
                    this.a.u(gVar, builder);
                }
                kVar.C(builder, zVar);
            }
        }

        @Override // com.google.protobuf.o1.d
        public void g(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException {
            k1.a builder;
            if (gVar.isRepeated()) {
                h1.a aVarNewBuilderForType = h1Var.newBuilderForType();
                kVar.y(gVar.getNumber(), aVarNewBuilderForType, zVar);
                addRepeatedField(gVar, aVarNewBuilderForType.buildPartial());
            } else if (!hasField(gVar)) {
                h1.a aVarNewBuilderForType2 = h1Var.newBuilderForType();
                kVar.y(gVar.getNumber(), aVarNewBuilderForType2, zVar);
                setField(gVar, aVarNewBuilderForType2);
            } else {
                Object objI = this.a.i(gVar);
                if (objI instanceof k1.a) {
                    builder = (k1.a) objI;
                } else {
                    builder = ((k1) objI).toBuilder();
                    this.a.u(gVar, builder);
                }
                kVar.y(gVar.getNumber(), builder, zVar);
            }
        }

        public Object h(q.g gVar) {
            return this.a.h(gVar);
        }

        @Override // com.google.protobuf.o1.d
        public boolean hasField(q.g gVar) {
            return this.a.m(gVar);
        }

        @Override // com.google.protobuf.o1.d
        public d setField(q.g gVar, Object obj) {
            this.a.u(gVar, obj);
            return this;
        }
    }

    interface d {

        public enum a {
            MESSAGE,
            EXTENSION_SET
        }

        x.b a(x xVar, q.b bVar, int i);

        d addRepeatedField(q.g gVar, Object obj);

        e3.d b(q.g gVar);

        Object c(j jVar, z zVar, q.g gVar, h1 h1Var) throws IOException;

        Object d(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException;

        a e();

        void f(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException;

        void g(k kVar, z zVar, q.g gVar, h1 h1Var) throws IOException;

        boolean hasField(q.g gVar);

        d setField(q.g gVar, Object obj);
    }

    static String a(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    private static void b(k kVar, x.b bVar, z zVar, d dVar) throws IOException {
        q.g gVar = bVar.a;
        dVar.setField(gVar, dVar.d(kVar, zVar, gVar, bVar.b));
    }

    static List<String> c(n1 n1Var) {
        ArrayList arrayList = new ArrayList();
        d(n1Var, "", arrayList);
        return arrayList;
    }

    private static void d(n1 n1Var, String str, List<String> list) {
        for (q.g gVar : n1Var.getDescriptorForType().k()) {
            if (gVar.D() && !n1Var.hasField(gVar)) {
                list.add(str + gVar.d());
            }
        }
        for (Map.Entry<q.g, Object> entry : n1Var.getAllFields().entrySet()) {
            q.g key = entry.getKey();
            Object value = entry.getValue();
            if (key.s() == q.g.b.MESSAGE) {
                if (key.isRepeated()) {
                    Iterator it = ((List) value).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        d((n1) it.next(), k(str, key, i), list);
                        i++;
                    }
                } else if (n1Var.hasField(key)) {
                    d((n1) value, k(str, key, -1), list);
                }
            }
        }
    }

    static int e(h1 h1Var, Map<q.g, Object> map) {
        boolean zK0 = h1Var.getDescriptorForType().p().k0();
        int iF = 0;
        for (Map.Entry<q.g, Object> entry : map.entrySet()) {
            q.g key = entry.getKey();
            Object value = entry.getValue();
            iF += (zK0 && key.z() && key.w() == q.g.c.MESSAGE && !key.isRepeated()) ? m.F(key.getNumber(), (h1) value) : f0.n(key, value);
        }
        x2 unknownFields = h1Var.getUnknownFields();
        return iF + (zK0 ? unknownFields.f() : unknownFields.getSerializedSize());
    }

    static boolean f(n1 n1Var) {
        for (q.g gVar : n1Var.getDescriptorForType().k()) {
            if (gVar.D() && !n1Var.hasField(gVar)) {
                return false;
            }
        }
        for (Map.Entry<q.g, Object> entry : n1Var.getAllFields().entrySet()) {
            q.g key = entry.getKey();
            if (key.s() == q.g.b.MESSAGE) {
                if (key.isRepeated()) {
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        if (!((h1) it.next()).isInitialized()) {
                            return false;
                        }
                    }
                } else if (!((h1) entry.getValue()).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    static boolean g(k kVar, x2.b bVar, z zVar, q.b bVar2, d dVar, int i) throws IOException {
        h1 h1Var;
        boolean z;
        Object objI;
        x.b bVarA;
        if (bVar2.p().k0() && i == e3.a) {
            j(kVar, bVar, zVar, bVar2, dVar);
            return true;
        }
        int iB = e3.b(i);
        int iA = e3.a(i);
        q.g gVarI = null;
        if (bVar2.s(iA)) {
            if (!(zVar instanceof x) || (bVarA = dVar.a((x) zVar, bVar2, iA)) == null) {
                h1Var = null;
            } else {
                gVarI = bVarA.a;
                h1Var = bVarA.b;
                if (h1Var == null && gVarI.s() == q.g.b.MESSAGE) {
                    throw new IllegalStateException("Message-typed extension lacked default instance: " + gVarI.c());
                }
            }
        } else if (dVar.e() == d.a.MESSAGE) {
            gVarI = bVar2.i(iA);
            h1Var = null;
        } else {
            h1Var = null;
        }
        boolean z2 = false;
        if (gVarI == null) {
            z = false;
            z2 = true;
        } else if (iB == f0.x(gVarI.getLiteType(), false)) {
            z = false;
        } else if (gVarI.C() && iB == f0.x(gVarI.getLiteType(), true)) {
            z = true;
        } else {
            z = false;
            z2 = true;
        }
        if (z2) {
            return bVar != null ? bVar.j(i, kVar) : kVar.P(i);
        }
        if (z) {
            int iQ = kVar.q(kVar.D());
            if (gVarI.getLiteType() == e3.b.ENUM) {
                while (kVar.e() > 0) {
                    int iU = kVar.u();
                    if (gVarI.E()) {
                        q.f fVarFindValueByNumber = gVarI.p().findValueByNumber(iU);
                        if (fVarFindValueByNumber != null) {
                            dVar.addRepeatedField(gVarI, fVarFindValueByNumber);
                        } else if (bVar != null) {
                            bVar.s(iA, iU);
                        }
                    } else {
                        dVar.addRepeatedField(gVarI, gVarI.p().i(iU));
                    }
                }
            } else {
                while (kVar.e() > 0) {
                    dVar.addRepeatedField(gVarI, e3.d(kVar, gVarI.getLiteType(), dVar.b(gVarI)));
                }
            }
            kVar.p(iQ);
        } else {
            int i2 = a.a[gVarI.w().ordinal()];
            if (i2 == 1) {
                dVar.g(kVar, zVar, gVarI, h1Var);
                return true;
            }
            if (i2 == 2) {
                dVar.f(kVar, zVar, gVarI, h1Var);
                return true;
            }
            if (i2 != 3) {
                objI = e3.d(kVar, gVarI.getLiteType(), dVar.b(gVarI));
            } else {
                int iU2 = kVar.u();
                if (gVarI.E()) {
                    q.f fVarFindValueByNumber2 = gVarI.p().findValueByNumber(iU2);
                    if (fVarFindValueByNumber2 == null) {
                        if (bVar != null) {
                            bVar.s(iA, iU2);
                        }
                        return true;
                    }
                    objI = fVarFindValueByNumber2;
                } else {
                    objI = gVarI.p().i(iU2);
                }
            }
            if (gVarI.isRepeated()) {
                dVar.addRepeatedField(gVarI, objI);
            } else {
                dVar.setField(gVarI, objI);
            }
        }
        return true;
    }

    static void h(h1.a aVar, x2.b bVar, k kVar, z zVar) throws IOException {
        b bVar2 = new b(aVar);
        q.b descriptorForType = aVar.getDescriptorForType();
        while (true) {
            int iL = kVar.L();
            if (iL == 0) {
                return;
            }
            x2.b bVar3 = bVar;
            k kVar2 = kVar;
            z zVar2 = zVar;
            if (!g(kVar2, bVar3, zVar2, descriptorForType, bVar2, iL)) {
                return;
            }
            kVar = kVar2;
            bVar = bVar3;
            zVar = zVar2;
        }
    }

    private static void i(j jVar, x.b bVar, z zVar, d dVar) throws IOException {
        q.g gVar = bVar.a;
        if (dVar.hasField(gVar) || z.c()) {
            dVar.setField(gVar, dVar.c(jVar, zVar, gVar, bVar.b));
        } else {
            dVar.setField(gVar, new r0(bVar.b, zVar, jVar));
        }
    }

    private static void j(k kVar, x2.b bVar, z zVar, q.b bVar2, d dVar) throws IOException {
        int iM = 0;
        j jVarS = null;
        x.b bVarA = null;
        while (true) {
            int iL = kVar.L();
            if (iL == 0) {
                break;
            }
            if (iL == e3.c) {
                iM = kVar.M();
                if (iM != 0 && (zVar instanceof x)) {
                    bVarA = dVar.a((x) zVar, bVar2, iM);
                }
            } else if (iL == e3.d) {
                if (iM == 0 || bVarA == null || !z.c()) {
                    jVarS = kVar.s();
                } else {
                    b(kVar, bVarA, zVar, dVar);
                    jVarS = null;
                }
            } else if (!kVar.P(iL)) {
                break;
            }
        }
        kVar.a(e3.b);
        if (jVarS == null || iM == 0) {
            return;
        }
        if (bVarA != null) {
            i(jVarS, bVarA, zVar, dVar);
        } else if (bVar != null) {
            bVar.i(iM, x2.c.t().e(jVarS).g());
        }
    }

    private static String k(String str, q.g gVar, int i) {
        StringBuilder sb = new StringBuilder(str);
        if (gVar.z()) {
            sb.append('(');
            sb.append(gVar.c());
            sb.append(')');
        } else {
            sb.append(gVar.d());
        }
        if (i != -1) {
            sb.append('[');
            sb.append(i);
            sb.append(']');
        }
        sb.append('.');
        return sb.toString();
    }

    static void l(h1 h1Var, Map<q.g, Object> map, m mVar, boolean z) throws IOException {
        boolean zK0 = h1Var.getDescriptorForType().p().k0();
        if (z) {
            TreeMap treeMap = new TreeMap(map);
            for (q.g gVar : h1Var.getDescriptorForType().k()) {
                if (gVar.D() && !treeMap.containsKey(gVar)) {
                    treeMap.put(gVar, h1Var.getField(gVar));
                }
            }
            map = treeMap;
        }
        for (Map.Entry<q.g, Object> entry : map.entrySet()) {
            q.g key = entry.getKey();
            Object value = entry.getValue();
            if (zK0 && key.z() && key.w() == q.g.c.MESSAGE && !key.isRepeated()) {
                mVar.M0(key.getNumber(), (h1) value);
            } else {
                f0.Q(key, value, mVar);
            }
        }
        x2 unknownFields = h1Var.getUnknownFields();
        if (zK0) {
            unknownFields.l(mVar);
        } else {
            unknownFields.writeTo(mVar);
        }
    }
}
