package vb0;

import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.shaded.protobuf.b0;
import gc0.e0;
import gc0.f0;
import gc0.i0;
import gc0.j0;
import gc0.o0;
import gc0.z;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes34.dex */
public final class l implements com.google.crypto.tink.internal.h {
    private final i0 a;
    private final List<c> b;
    private final com.google.crypto.tink.internal.l c;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f0.values().length];
            a = iArr;
            try {
                iArr[f0.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[f0.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[f0.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class b {
        private final List<a> a = new ArrayList();
        private GeneralSecurityException b = null;
        private com.google.crypto.tink.internal.l c = com.google.crypto.tink.internal.l.b;
        private boolean d = false;

        public static final class a {
            private boolean a;
            private i b;
            private final g c;
            private final t d;
            private C0036b e;
            private b f;

            /* synthetic */ a(t tVar, a aVar) {
                this(tVar);
            }

            public a i() {
                b bVar = this.f;
                if (bVar != null) {
                    bVar.e();
                }
                this.a = true;
                return this;
            }

            public a j() {
                this.e = C0036b.e();
                return this;
            }

            private a(t tVar) {
                this.b = i.b;
                this.e = null;
                this.f = null;
                this.c = null;
                this.d = tVar;
            }
        }

        /* JADX INFO: renamed from: vb0.l$b$b, reason: collision with other inner class name */
        private static class C0036b {
            private static final C0036b b = new C0036b();
            private final int a = 0;

            private C0036b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int d() {
                return this.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static C0036b e() {
                return b;
            }
        }

        private static void d(List<a> list) throws GeneralSecurityException {
            for (int i = 0; i < list.size() - 1; i++) {
                if (list.get(i).e == C0036b.b && list.get(i + 1).e != C0036b.b) {
                    throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            Iterator<a> it = this.a.iterator();
            while (it.hasNext()) {
                it.next().a = false;
            }
        }

        private static int f(a aVar, Set<Integer> set) throws GeneralSecurityException {
            if (aVar.e != null) {
                return aVar.e == C0036b.b ? g(set) : aVar.e.d();
            }
            throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
        }

        private static int g(Set<Integer> set) {
            int iF = 0;
            while (true) {
                if (iF != 0 && !set.contains(Integer.valueOf(iF))) {
                    return iF;
                }
                iF = m0.f();
            }
        }

        public b b(a aVar) {
            if (aVar.f != null) {
                throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
            }
            if (aVar.a) {
                e();
            }
            aVar.f = this;
            this.a.add(aVar);
            return this;
        }

        public l c() throws GeneralSecurityException {
            c cVar;
            i0.c cVarG;
            if (this.b != null) {
                throw new GeneralSecurityException("Cannot build keyset due to error in original", this.b);
            }
            if (this.d) {
                throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
            }
            this.d = true;
            i0.b bVarY = i0.Y();
            ArrayList arrayList = new ArrayList(this.a.size());
            d(this.a);
            HashSet hashSet = new HashSet();
            a aVar = null;
            Integer numValueOf = null;
            for (a aVar2 : this.a) {
                if (aVar2.b == null) {
                    throw new GeneralSecurityException("Key Status not set.");
                }
                int iF = f(aVar2, hashSet);
                if (hashSet.contains(Integer.valueOf(iF))) {
                    throw new GeneralSecurityException("Id " + iF + " is used twice in the keyset");
                }
                hashSet.add(Integer.valueOf(iF));
                if (aVar2.c != null) {
                    cVar = new c(aVar2.c, aVar2.b, iF, aVar2.a, null);
                    cVarG = l.g(aVar2.c, aVar2.b, iF);
                } else {
                    g gVarC = com.google.crypto.tink.internal.p.f().c(aVar2.d, aVar2.d.a() ? Integer.valueOf(iF) : null);
                    cVar = new c(gVarC, aVar2.b, iF, aVar2.a, null);
                    cVarG = l.g(gVarC, aVar2.b, iF);
                }
                bVarY.r(cVarG);
                if (aVar2.a) {
                    if (numValueOf != null) {
                        throw new GeneralSecurityException("Two primaries were set");
                    }
                    numValueOf = Integer.valueOf(iF);
                    if (aVar2.b != i.b) {
                        throw new GeneralSecurityException("Primary key is not enabled");
                    }
                }
                arrayList.add(cVar);
            }
            if (numValueOf == null) {
                throw new GeneralSecurityException("No primary was set");
            }
            bVarY.s(numValueOf.intValue());
            i0 i0Var = (i0) bVarY.e();
            l.f(i0Var);
            return new l(i0Var, arrayList, this.c, aVar);
        }
    }

    public static final class c implements com.google.crypto.tink.internal.h.a {
        private final g a;
        private final i b;
        private final int c;
        private final boolean d;

        /* synthetic */ c(g gVar, i iVar, int i, boolean z, a aVar) {
            this(gVar, iVar, i, z);
        }

        public boolean a() {
            return this.d;
        }

        @Override // com.google.crypto.tink.internal.h.a
        public int getId() {
            return this.c;
        }

        @Override // com.google.crypto.tink.internal.h.a
        public g getKey() {
            return this.a;
        }

        @Override // com.google.crypto.tink.internal.h.a
        public i getStatus() {
            return this.b;
        }

        private c(g gVar, i iVar, int i, boolean z) {
            this.a = gVar;
            this.b = iVar;
            this.c = i;
            this.d = z;
        }
    }

    /* synthetic */ l(i0 i0Var, List list, com.google.crypto.tink.internal.l lVar, a aVar) throws GeneralSecurityException {
        this(i0Var, list, lVar);
    }

    private static g A(i0.c cVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.w.c().g(C(cVar), f.a());
    }

    private static i0.c B(int i, f0 f0Var, com.google.crypto.tink.internal.f0 f0Var2) {
        return (i0.c) i0.c.Z().r(e0.X().s(f0Var2.f()).t(f0Var2.g()).r(f0Var2.d())).u(f0Var).s(i).t(f0Var2.e()).e();
    }

    private static com.google.crypto.tink.internal.f0 C(i0.c cVar) throws GeneralSecurityException {
        return com.google.crypto.tink.internal.f0.b(cVar.U().V(), cVar.U().W(), cVar.U().U(), cVar.W(), cVar.W() == o0.RAW ? null : Integer.valueOf(cVar.V()));
    }

    private static void D(i0 i0Var) throws GeneralSecurityException {
        HashSet hashSet = new HashSet();
        for (i0.c cVar : i0Var.W()) {
            if (hashSet.contains(Integer.valueOf(cVar.V()))) {
                throw new GeneralSecurityException("KeyID " + cVar.V() + " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
            hashSet.add(Integer.valueOf(cVar.V()));
        }
        if (!hashSet.contains(Integer.valueOf(i0Var.X()))) {
            throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
        }
    }

    private static void e(z zVar) throws GeneralSecurityException {
        if (zVar == null || zVar.S().size() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(i0 i0Var) throws GeneralSecurityException {
        if (i0Var == null || i0Var.V() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i0.c g(g gVar, i iVar, int i) throws GeneralSecurityException {
        com.google.crypto.tink.internal.f0 f0Var = (com.google.crypto.tink.internal.f0) com.google.crypto.tink.internal.w.c().n(gVar, com.google.crypto.tink.internal.f0.class, f.a());
        Integer numC = f0Var.c();
        if (numC == null || numC.intValue() == i) {
            return B(i, z(iVar), f0Var);
        }
        throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    private static i0 h(z zVar, vb0.a aVar, byte[] bArr) throws GeneralSecurityException {
        try {
            i0 i0VarA0 = i0.a0(aVar.b(zVar.S().t(), bArr), com.google.crypto.tink.shaded.protobuf.p.b());
            f(i0VarA0);
            return i0VarA0;
        } catch (b0 unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    private static z i(i0 i0Var, vb0.a aVar, byte[] bArr) throws GeneralSecurityException {
        return (z) z.T().r(com.google.crypto.tink.shaded.protobuf.h.g(aVar.a(i0Var.g(), bArr))).s(y.b(i0Var)).e();
    }

    private c j(int i) {
        if (this.b.get(i) != null) {
            return this.b.get(i);
        }
        throw new IllegalStateException("Keyset-Entry at position " + i + " has wrong status or key parsing failed");
    }

    static final l k(i0 i0Var) throws GeneralSecurityException {
        f(i0Var);
        return new l(i0Var, p(i0Var), com.google.crypto.tink.internal.l.b);
    }

    public static b.a l(t tVar) {
        return new b.a(tVar, null);
    }

    public static final l m(j jVar) throws GeneralSecurityException {
        return n(jVar.d());
    }

    public static final l n(t tVar) throws GeneralSecurityException {
        return w().b(l(tVar).j().i()).c();
    }

    private static List<c> p(i0 i0Var) throws GeneralSecurityException {
        ArrayList arrayList = new ArrayList(i0Var.V());
        for (i0.c cVar : i0Var.W()) {
            int iV = cVar.V();
            try {
                arrayList.add(new c(A(cVar), x(cVar.X()), iV, iV == i0Var.X(), null));
            } catch (GeneralSecurityException e) {
                if (zb0.a.a.getValue()) {
                    throw new GeneralSecurityException("Parsing of a single key failed (maybe wrong status?) and Tink is configured via validateKeysetsOnParsing to reject such keysets.", e);
                }
                arrayList.add(null);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    private <P> P v(com.google.crypto.tink.internal.d dVar, Class<P> cls) throws GeneralSecurityException {
        y.d(this.a);
        for (int i = 0; i < size(); i++) {
            if (this.b.get(i) == null) {
                throw new GeneralSecurityException("Key parsing of key with index " + i + " and type_url " + this.a.U(i).U().V() + " failed, unable to get primitive");
            }
        }
        return (P) dVar.a(this, this.c, cls);
    }

    public static b w() {
        return new b();
    }

    private static i x(f0 f0Var) throws GeneralSecurityException {
        int i = a.a[f0Var.ordinal()];
        if (i == 1) {
            return i.b;
        }
        if (i == 2) {
            return i.c;
        }
        if (i == 3) {
            return i.d;
        }
        throw new GeneralSecurityException("Unknown key status");
    }

    @Deprecated
    public static final l y(n nVar, vb0.a aVar, byte[] bArr) throws GeneralSecurityException, IOException {
        z zVarA = nVar.a();
        e(zVarA);
        return k(h(zVarA, aVar, bArr));
    }

    private static f0 z(i iVar) {
        if (i.b.equals(iVar)) {
            return f0.ENABLED;
        }
        if (i.c.equals(iVar)) {
            return f0.DISABLED;
        }
        if (i.d.equals(iVar)) {
            return f0.DESTROYED;
        }
        throw new IllegalStateException("Unknown key status");
    }

    @Deprecated
    public void E(o oVar, vb0.a aVar, byte[] bArr) throws GeneralSecurityException, IOException {
        oVar.a(i(this.a, aVar, bArr));
    }

    @Override // com.google.crypto.tink.internal.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public c a(int i) {
        if (i >= 0 && i < size()) {
            return j(i);
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + " for keyset of size " + size());
    }

    i0 q() {
        return this.a;
    }

    @Deprecated
    public j0 r() {
        return y.b(this.a);
    }

    @Override // com.google.crypto.tink.internal.h
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public c b() {
        for (c cVar : this.b) {
            if (cVar != null && cVar.a()) {
                if (cVar.getStatus() == i.b) {
                    return cVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    @Override // com.google.crypto.tink.internal.h
    public int size() {
        return this.b.size();
    }

    @Deprecated
    public <P> P t(Class<P> cls) throws GeneralSecurityException {
        return (P) u(u.a(), cls);
    }

    public String toString() {
        return r().toString();
    }

    public <P> P u(d dVar, Class<P> cls) throws GeneralSecurityException {
        if (dVar instanceof com.google.crypto.tink.internal.d) {
            return (P) v((com.google.crypto.tink.internal.d) dVar, cls);
        }
        throw new GeneralSecurityException("Currently only subclasses of InternalConfiguration are accepted");
    }

    private l(i0 i0Var, List<c> list, com.google.crypto.tink.internal.l lVar) throws GeneralSecurityException {
        this.a = i0Var;
        this.b = list;
        this.c = lVar;
        if (zb0.a.a.getValue()) {
            D(i0Var);
        }
    }
}
