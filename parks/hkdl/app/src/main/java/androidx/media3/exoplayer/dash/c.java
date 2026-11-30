package androidx.media3.exoplayer.dash;

import a7.i;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.upstream.k;
import androidx.media3.exoplayer.upstream.n;
import c6.d0;
import com.google.common.base.h;
import com.google.common.base.w;
import com.google.common.collect.j0;
import com.google.common.collect.u0;
import com.google.common.collect.v0;
import g6.k2;
import j6.g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import l6.t;
import l6.u;
import x5.e0;
import z5.t0;
import z6.b1;
import z6.c0;
import z6.c1;
import z6.j;
import z6.l0;
import z6.l1;
import z6.s;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c implements c0, c1.a<i<androidx.media3.exoplayer.dash.a>>, i.b<androidx.media3.exoplayer.dash.a> {
    private static final Pattern B = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern C = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    private long A;
    final int a;
    private final androidx.media3.exoplayer.dash.a.InterfaceC0016a b;
    private final d0 c;
    private final u d;
    private final k e;
    private final i6.b f;
    private final long g;
    private final n h;
    private final androidx.media3.exoplayer.upstream.b i;
    private final l1 j;
    private final a[] k;
    private final j l;
    private final f m;
    private final l0.a o;
    private final t.a p;
    private final k2 q;
    private final w<androidx.media3.exoplayer.util.b> r;
    private c0.a s;
    private c1 v;
    private j6.c w;
    private int x;
    private List<j6.f> y;
    private boolean z = true;
    private i<androidx.media3.exoplayer.dash.a>[] t = J(0);
    private e[] u = new e[0];
    private final IdentityHashMap<i<androidx.media3.exoplayer.dash.a>, f.c> n = new IdentityHashMap<>();

    private static final class a {
        public final int[] a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final j0<androidx.media3.common.a> h;

        private a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i10, j0<androidx.media3.common.a> j0Var) {
            this.b = i;
            this.a = iArr;
            this.c = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.d = i10;
            this.h = j0Var;
        }

        public static a a(int[] iArr, int i, j0<androidx.media3.common.a> j0Var) {
            return new a(3, 1, iArr, i, -1, -1, -1, j0Var);
        }

        public static a b(int[] iArr, int i) {
            return new a(5, 1, iArr, i, -1, -1, -1, j0.w());
        }

        public static a c(int i) {
            return new a(5, 2, new int[0], -1, -1, -1, i, j0.w());
        }

        public static a d(int i, int[] iArr, int i2, int i3, int i4) {
            return new a(i, 0, iArr, i2, i3, i4, -1, j0.w());
        }
    }

    public c(int i, j6.c cVar, i6.b bVar, int i2, androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, d0 d0Var, androidx.media3.exoplayer.upstream.e eVar, u uVar, t.a aVar, k kVar, l0.a aVar2, long j, n nVar, androidx.media3.exoplayer.upstream.b bVar2, j jVar, f.b bVar3, k2 k2Var, w<androidx.media3.exoplayer.util.b> wVar) {
        this.a = i;
        this.w = cVar;
        this.f = bVar;
        this.x = i2;
        this.b = interfaceC0016a;
        this.c = d0Var;
        this.d = uVar;
        this.p = aVar;
        this.e = kVar;
        this.o = aVar2;
        this.g = j;
        this.h = nVar;
        this.i = bVar2;
        this.l = jVar;
        this.q = k2Var;
        this.r = wVar;
        this.m = new f(cVar, bVar3, bVar2);
        this.v = jVar.empty();
        g gVarD = cVar.d(i2);
        List<j6.f> list = gVarD.d;
        this.y = list;
        Pair<l1, a[]> pairV = v(uVar, interfaceC0016a, gVarD.c, list);
        this.j = (l1) pairV.first;
        this.k = (a[]) pairV.second;
    }

    private static j6.e A(List<j6.e> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            j6.e eVar = list.get(i);
            if (str.equals(eVar.a)) {
                return eVar;
            }
        }
        return null;
    }

    private static j6.e B(List<j6.e> list) {
        return A(list, "http://dashif.org/guidelines/trickmode");
    }

    private static androidx.media3.common.a[] C(List<j6.a> list, int[] iArr) {
        for (int i : iArr) {
            j6.a aVar = list.get(i);
            List<j6.e> list2 = list.get(i).d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                j6.e eVar = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.a)) {
                    return L(eVar, B, new androidx.media3.common.a.b().y0("application/cea-608").j0(aVar.a + ":cea608").P());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.a)) {
                    return L(eVar, C, new androidx.media3.common.a.b().y0("application/cea-708").j0(aVar.a + ":cea708").P());
                }
            }
        }
        return new androidx.media3.common.a[0];
    }

    private static int[][] D(List<j6.a> list) {
        j6.e eVarZ;
        Integer num;
        int size = list.size();
        HashMap mapP = v0.p(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            mapP.put(Long.valueOf(list.get(i).a), Integer.valueOf(i));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
            sparseArray.put(i, arrayList2);
        }
        for (int i2 = 0; i2 < size; i2++) {
            j6.a aVar = list.get(i2);
            j6.e eVarB = B(aVar.e);
            if (eVarB == null) {
                eVarB = B(aVar.f);
            }
            int iIntValue = (eVarB == null || (num = (Integer) mapP.get(Long.valueOf(Long.parseLong(eVarB.b)))) == null || !y(aVar, list.get(num.intValue()))) ? i2 : num.intValue();
            if (iIntValue == i2 && (eVarZ = z(aVar.f)) != null) {
                for (String str : t0.v1(eVarZ.b, ",")) {
                    Integer num2 = (Integer) mapP.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null && y(aVar, list.get(num2.intValue()))) {
                        iIntValue = Math.min(iIntValue, num2.intValue());
                    }
                }
            }
            if (iIntValue != i2) {
                List list2 = (List) sparseArray.get(i2);
                List list3 = (List) sparseArray.get(iIntValue);
                list3.addAll(list2);
                sparseArray.put(i2, list3);
                arrayList.remove(list2);
            }
        }
        int size2 = arrayList.size();
        int[][] iArr = new int[size2][];
        for (int i3 = 0; i3 < size2; i3++) {
            int[] iArrP = com.google.common.primitives.g.p((Collection) arrayList.get(i3));
            iArr[i3] = iArrP;
            Arrays.sort(iArrP);
        }
        return iArr;
    }

    private int E(int i, int[] iArr) {
        int i2 = iArr[i];
        if (i2 == -1) {
            return -1;
        }
        int i3 = this.k[i2].e;
        for (int i4 = 0; i4 < iArr.length; i4++) {
            int i5 = iArr[i4];
            if (i5 == i3 && this.k[i5].c == 0) {
                return i4;
            }
        }
        return -1;
    }

    private int[] F(r[] rVarArr) {
        int[] iArr = new int[rVarArr.length];
        for (int i = 0; i < rVarArr.length; i++) {
            r rVar = rVarArr[i];
            if (rVar != null) {
                iArr[i] = this.j.d(rVar.getTrackGroup());
            } else {
                iArr[i] = -1;
            }
        }
        return iArr;
    }

    private static boolean G(List<j6.a> list, int[] iArr) {
        for (int i : iArr) {
            List<j6.j> list2 = list.get(i).c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int H(int i, List<j6.a> list, int[][] iArr, boolean[] zArr, androidx.media3.common.a[][] aVarArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (G(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            androidx.media3.common.a[] aVarArrC = C(list, iArr[i3]);
            aVarArr[i3] = aVarArrC;
            if (aVarArrC.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    private static void I(androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, androidx.media3.common.a[] aVarArr) {
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = interfaceC0016a.d(aVarArr[i]);
        }
    }

    private static i<androidx.media3.exoplayer.dash.a>[] J(int i) {
        return new i[i];
    }

    private static androidx.media3.common.a[] L(j6.e eVar, Pattern pattern, androidx.media3.common.a aVar) {
        String str = eVar.b;
        if (str == null) {
            return new androidx.media3.common.a[]{aVar};
        }
        String[] strArrV1 = t0.v1(str, ";");
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[strArrV1.length];
        for (int i = 0; i < strArrV1.length; i++) {
            Matcher matcher = pattern.matcher(strArrV1[i]);
            if (!matcher.matches()) {
                return new androidx.media3.common.a[]{aVar};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            aVarArr[i] = aVar.b().j0(aVar.a + ":" + i2).Q(i2).n0(matcher.group(2)).P();
        }
        return aVarArr;
    }

    private void N(r[] rVarArr, boolean[] zArr, b1[] b1VarArr) {
        for (int i = 0; i < rVarArr.length; i++) {
            if (rVarArr[i] == null || !zArr[i]) {
                b1 b1Var = b1VarArr[i];
                if (b1Var instanceof i) {
                    ((i) b1Var).U(this);
                } else if (b1Var instanceof i.a) {
                    ((i.a) b1Var).c();
                }
                b1VarArr[i] = null;
            }
        }
    }

    private void O(r[] rVarArr, b1[] b1VarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            if ((b1Var instanceof s) || (b1Var instanceof i.a)) {
                int iE = E(i, iArr);
                if (iE == -1) {
                    z = b1VarArr[i] instanceof s;
                } else {
                    b1 b1Var2 = b1VarArr[i];
                    z = (b1Var2 instanceof i.a) && ((i.a) b1Var2).a == b1VarArr[iE];
                }
                if (!z) {
                    b1 b1Var3 = b1VarArr[i];
                    if (b1Var3 instanceof i.a) {
                        ((i.a) b1Var3).c();
                    }
                    b1VarArr[i] = null;
                }
            }
        }
    }

    private void P(r[] rVarArr, b1[] b1VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < rVarArr.length; i++) {
            r rVar = rVarArr[i];
            if (rVar != null) {
                b1 b1Var = b1VarArr[i];
                if (b1Var == null) {
                    zArr[i] = true;
                    a aVar = this.k[iArr[i]];
                    int i2 = aVar.c;
                    if (i2 == 0) {
                        b1VarArr[i] = t(aVar, rVar, j);
                    } else if (i2 == 2) {
                        b1VarArr[i] = new e(this.y.get(aVar.d), rVar.getTrackGroup().a(0), this.w.d);
                    }
                } else if (b1Var instanceof i) {
                    ((androidx.media3.exoplayer.dash.a) ((i) b1Var).H()).b(rVar);
                }
            }
        }
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            if (b1VarArr[i3] == null && rVarArr[i3] != null) {
                a aVar2 = this.k[iArr[i3]];
                if (aVar2.c == 1) {
                    int iE = E(i3, iArr);
                    if (iE == -1) {
                        b1VarArr[i3] = new s();
                    } else {
                        b1VarArr[i3] = ((i) b1VarArr[iE]).X(j, aVar2.b);
                    }
                }
            }
        }
    }

    private static void p(List<j6.f> list, e0[] e0VarArr, a[] aVarArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            j6.f fVar = list.get(i2);
            e0VarArr[i] = new e0(fVar.a() + ":" + i2, new androidx.media3.common.a[]{new androidx.media3.common.a.b().j0(fVar.a()).y0("application/x-emsg").P()});
            aVarArr[i] = a.c(i2);
            i2++;
            i++;
        }
    }

    private static int r(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, List<j6.a> list, int[][] iArr, int i, boolean[] zArr, androidx.media3.common.a[][] aVarArr, e0[] e0VarArr, a[] aVarArr2) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i) {
            int[] iArr2 = iArr[i4];
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr2) {
                arrayList.addAll(list.get(i10).c);
            }
            int size = arrayList.size();
            androidx.media3.common.a[] aVarArr3 = new androidx.media3.common.a[size];
            for (int i11 = 0; i11 < size; i11++) {
                androidx.media3.common.a aVar = ((j6.j) arrayList.get(i11)).b;
                aVarArr3[i11] = aVar.b().X(uVar.i(aVar)).P();
            }
            j6.a aVar2 = list.get(iArr2[0]);
            long j = aVar2.a;
            String string = j != -1 ? Long.toString(j) : "unset:" + i4;
            int i12 = i5 + 1;
            if (zArr[i4]) {
                i2 = i5 + 2;
            } else {
                i2 = i12;
                i12 = -1;
            }
            if (aVarArr[i4].length != 0) {
                i3 = i2 + 1;
            } else {
                i3 = i2;
                i2 = -1;
            }
            I(interfaceC0016a, aVarArr3);
            e0VarArr[i5] = new e0(string, aVarArr3);
            aVarArr2[i5] = a.d(aVar2.b, iArr2, i5, i12, i2);
            if (i12 != -1) {
                String str = string + ":emsg";
                e0VarArr[i12] = new e0(str, new androidx.media3.common.a[]{new androidx.media3.common.a.b().j0(str).y0("application/x-emsg").P()});
                aVarArr2[i12] = a.b(iArr2, i5);
            }
            if (i2 != -1) {
                aVarArr2[i2] = a.a(iArr2, i5, j0.t(aVarArr[i4]));
                I(interfaceC0016a, aVarArr[i4]);
                e0VarArr[i2] = new e0(string + ":cc", aVarArr[i4]);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    private i<androidx.media3.exoplayer.dash.a> t(a aVar, r rVar, long j) {
        int i;
        e0 e0VarB;
        int i2;
        int i3 = aVar.f;
        boolean z = i3 != -1;
        if (z) {
            e0VarB = this.j.b(i3);
            i = 1;
        } else {
            i = 0;
            e0VarB = null;
        }
        int i4 = aVar.g;
        j0<androidx.media3.common.a> j0VarW = i4 != -1 ? this.k[i4].h : j0.w();
        int size = i + j0VarW.size();
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[size];
        int[] iArr = new int[size];
        if (z) {
            aVarArr[0] = e0VarB.a(0);
            iArr[0] = 5;
            i2 = 1;
        } else {
            i2 = 0;
        }
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < j0VarW.size(); i5++) {
            androidx.media3.common.a aVar2 = (androidx.media3.common.a) j0VarW.get(i5);
            aVarArr[i2] = aVar2;
            iArr[i2] = 3;
            arrayList.add(aVar2);
            i2++;
        }
        f.c cVarK = (this.w.d && z) ? this.m.k() : null;
        androidx.media3.exoplayer.dash.a aVarE = this.b.e(this.h, this.w, this.f, this.x, aVar.a, rVar, aVar.b, this.g, z, arrayList, cVarK, this.c, this.q, null);
        f.c cVar = cVarK;
        int i10 = aVar.b;
        androidx.media3.exoplayer.upstream.b bVar = this.i;
        u uVar = this.d;
        t.a aVar3 = this.p;
        k kVar = this.e;
        l0.a aVar4 = this.o;
        boolean z2 = this.z;
        w<androidx.media3.exoplayer.util.b> wVar = this.r;
        i<androidx.media3.exoplayer.dash.a> iVar = new i<>(i10, iArr, aVarArr, aVarE, this, bVar, j, uVar, aVar3, kVar, aVar4, z2, wVar != null ? (androidx.media3.exoplayer.util.b) wVar.get() : null);
        synchronized (this) {
            this.n.put(iVar, cVar);
        }
        return iVar;
    }

    private static Pair<l1, a[]> v(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0016a interfaceC0016a, List<j6.a> list, List<j6.f> list2) {
        int[][] iArrD = D(list);
        int length = iArrD.length;
        boolean[] zArr = new boolean[length];
        androidx.media3.common.a[][] aVarArr = new androidx.media3.common.a[length][];
        int iH = H(length, list, iArrD, zArr, aVarArr) + length + list2.size();
        e0[] e0VarArr = new e0[iH];
        a[] aVarArr2 = new a[iH];
        p(list2, e0VarArr, aVarArr2, r(uVar, interfaceC0016a, list, iArrD, length, zArr, aVarArr, e0VarArr, aVarArr2));
        return Pair.create(new l1(e0VarArr), aVarArr2);
    }

    private static boolean y(j6.a aVar, j6.a aVar2) {
        if (aVar.b != aVar2.b) {
            return false;
        }
        if (aVar.c.isEmpty() || aVar2.c.isEmpty()) {
            return true;
        }
        androidx.media3.common.a aVar3 = aVar.c.get(0).b;
        androidx.media3.common.a aVar4 = aVar2.c.get(0).b;
        return Objects.equals(aVar3.d, aVar4.d) && (aVar3.f & (-16385)) == (aVar4.f & (-16385));
    }

    private static j6.e z(List<j6.e> list) {
        return A(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public void k(i<androidx.media3.exoplayer.dash.a> iVar) {
        this.s.k(this);
    }

    public void M() {
        this.m.o();
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            iVar.U(this);
        }
        this.s = null;
    }

    public void Q(j6.c cVar, int i) {
        this.w = cVar;
        this.x = i;
        this.m.q(cVar);
        i<androidx.media3.exoplayer.dash.a>[] iVarArr = this.t;
        if (iVarArr != null) {
            for (i<androidx.media3.exoplayer.dash.a> iVar : iVarArr) {
                ((androidx.media3.exoplayer.dash.a) iVar.H()).f(cVar, i);
            }
            this.s.k(this);
        }
        this.y = cVar.d(i).d;
        for (e eVar : this.u) {
            for (j6.f fVar : this.y) {
                if (fVar.a().equals(eVar.b())) {
                    eVar.e(fVar, cVar.d && i == cVar.e() - 1);
                    break;
                }
            }
        }
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.v.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            if (iVar.a == 2) {
                return iVar.c(j, l0Var);
            }
        }
        return j;
    }

    @Override // a7.i.b
    public synchronized void d(i<androidx.media3.exoplayer.dash.a> iVar) {
        f.c cVarRemove = this.n.remove(iVar);
        if (cVarRemove != null) {
            cVarRemove.o();
        }
    }

    @Override // z6.c0, z6.c1
    public long e() {
        return this.v.e();
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            if (!iVar.b()) {
                iVar.G(this.w.g(this.x));
            }
        }
        this.v.f(j);
    }

    @Override // z6.c0, z6.c1
    public boolean g(k1 k1Var) {
        return this.v.g(k1Var);
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return this.v.h();
    }

    @Override // z6.c0
    public List<StreamKey> j(List<r> list) {
        List<j6.a> list2 = this.w.d(this.x).c;
        ArrayList arrayList = new ArrayList();
        for (r rVar : list) {
            a aVar = this.k[this.j.d(rVar.getTrackGroup())];
            if (aVar.c == 0) {
                int[] iArr = aVar.a;
                int length = rVar.length();
                int[] iArr2 = new int[length];
                for (int i = 0; i < rVar.length(); i++) {
                    iArr2[i] = rVar.getIndexInTrackGroup(i);
                }
                Arrays.sort(iArr2);
                int size = list2.get(iArr[0]).c.size();
                int i2 = 0;
                int i3 = 0;
                for (int i4 = 0; i4 < length; i4++) {
                    int i5 = iArr2[i4];
                    while (true) {
                        int i10 = i3 + size;
                        if (i5 >= i10) {
                            i2++;
                            size = list2.get(iArr[i2]).c.size();
                            i3 = i10;
                        }
                    }
                    arrayList.add(new StreamKey(this.x, iArr[i2], i5 - i3));
                }
            }
        }
        return arrayList;
    }

    @Override // z6.c0
    public long l(long j) throws Throwable {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            iVar.W(j);
        }
        for (e eVar : this.u) {
            eVar.c(j);
        }
        return j;
    }

    @Override // z6.c0
    public long m() {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            if (iVar.C()) {
                return this.A;
            }
        }
        return -9223372036854775807L;
    }

    @Override // z6.c0
    public l1 q() {
        return this.j;
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.s = aVar;
        aVar.i(this);
    }

    @Override // z6.c0
    public void u() throws IOException {
        this.h.a();
    }

    @Override // z6.c0
    public long w(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        int[] iArrF = F(rVarArr);
        N(rVarArr, zArr, b1VarArr);
        O(rVarArr, b1VarArr, iArrF);
        P(rVarArr, b1VarArr, zArr2, j, iArrF);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (b1 b1Var : b1VarArr) {
            if (b1Var instanceof i) {
                arrayList.add((i) b1Var);
            } else if (b1Var instanceof e) {
                arrayList2.add((e) b1Var);
            }
        }
        i<androidx.media3.exoplayer.dash.a>[] iVarArrJ = J(arrayList.size());
        this.t = iVarArrJ;
        arrayList.toArray(iVarArrJ);
        e[] eVarArr = new e[arrayList2.size()];
        this.u = eVarArr;
        arrayList2.toArray(eVarArr);
        this.v = this.l.a(arrayList, u0.n(arrayList, new h() { // from class: androidx.media3.exoplayer.dash.b
            public final Object apply(Object obj) {
                return j0.x(Integer.valueOf(((i) obj).a));
            }
        }));
        if (this.z) {
            this.z = false;
            this.A = j;
        }
        return j;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            iVar.x(j, z);
        }
    }
}
