package androidx.media3.exoplayer.dash;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.exoplayer.k1;
import b7.b1;
import b7.c0;
import b7.c1;
import b7.j;
import b7.l0;
import b7.l1;
import b7.s;
import c7.i;
import com.google.common.base.z;
import com.google.common.collect.n1;
import com.google.common.collect.q1;
import com.google.common.collect.v0;
import e6.e0;
import e7.r;
import f7.k;
import f7.n;
import h6.q0;
import j6.x;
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
import l6.d0;
import m6.k2;
import p6.g;
import q6.t;
import q6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class c implements c0, c1.a<i<androidx.media3.exoplayer.dash.a>>, i.b<androidx.media3.exoplayer.dash.a> {
    private static final Pattern B = Pattern.compile("CC([1-4])=(.+)");
    private static final Pattern C = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    private long A;
    final int a;
    private final androidx.media3.exoplayer.dash.a.InterfaceC0031a b;
    private final x c;
    private final u d;
    private final k e;
    private final o6.b f;
    private final long g;
    private final n h;
    private final f7.b i;
    private final l1 j;
    private final a[] k;
    private final j l;
    private final f m;
    private final l0.a o;
    private final t.a p;
    private final k2 q;
    private final z<g7.a> r;
    private c0.a s;
    private c1 v;
    private p6.c w;
    private int x;
    private List<p6.f> y;
    private boolean z = true;
    private i<androidx.media3.exoplayer.dash.a>[] t = y(0);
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
        public final v0<androidx.media3.common.a> h;

        private a(int i, int i2, int[] iArr, int i3, int i4, int i5, int i10, v0<androidx.media3.common.a> v0Var) {
            this.b = i;
            this.a = iArr;
            this.c = i2;
            this.e = i3;
            this.f = i4;
            this.g = i5;
            this.d = i10;
            this.h = v0Var;
        }

        public static a a(int[] iArr, int i, v0<androidx.media3.common.a> v0Var) {
            return new a(3, 1, iArr, i, -1, -1, -1, v0Var);
        }

        public static a b(int[] iArr, int i) {
            return new a(5, 1, iArr, i, -1, -1, -1, v0.y());
        }

        public static a c(int i) {
            return new a(5, 2, new int[0], -1, -1, -1, i, v0.y());
        }

        public static a d(int i, int[] iArr, int i2, int i3, int i4) {
            return new a(i, 0, iArr, i2, i3, i4, -1, v0.y());
        }
    }

    public c(int i, p6.c cVar, o6.b bVar, int i2, androidx.media3.exoplayer.dash.a.InterfaceC0031a interfaceC0031a, x xVar, f7.e eVar, u uVar, t.a aVar, k kVar, l0.a aVar2, long j, n nVar, f7.b bVar2, j jVar, f.b bVar3, k2 k2Var, z<g7.a> zVar) {
        this.a = i;
        this.w = cVar;
        this.f = bVar;
        this.x = i2;
        this.b = interfaceC0031a;
        this.c = xVar;
        this.d = uVar;
        this.p = aVar;
        this.e = kVar;
        this.o = aVar2;
        this.g = j;
        this.h = nVar;
        this.i = bVar2;
        this.l = jVar;
        this.q = k2Var;
        this.r = zVar;
        this.m = new f(cVar, bVar3, bVar2);
        this.v = jVar.empty();
        g gVarC = cVar.c(i2);
        List<p6.f> list = gVarC.d;
        this.y = list;
        Pair<l1, a[]> pairM = m(uVar, interfaceC0031a, gVarC.c, list);
        this.j = (l1) pairM.first;
        this.k = (a[]) pairM.second;
    }

    private static androidx.media3.common.a[] A(p6.e eVar, Pattern pattern, androidx.media3.common.a aVar) {
        String str = eVar.b;
        if (str == null) {
            return new androidx.media3.common.a[]{aVar};
        }
        String[] strArrS1 = q0.s1(str, ";");
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[strArrS1.length];
        for (int i = 0; i < strArrS1.length; i++) {
            Matcher matcher = pattern.matcher(strArrS1[i]);
            if (!matcher.matches()) {
                return new androidx.media3.common.a[]{aVar};
            }
            int i2 = Integer.parseInt(matcher.group(1));
            aVarArr[i] = aVar.b().j0(aVar.a + ":" + i2).Q(i2).n0(matcher.group(2)).P();
        }
        return aVarArr;
    }

    private void C(r[] rVarArr, boolean[] zArr, b1[] b1VarArr) {
        for (int i = 0; i < rVarArr.length; i++) {
            if (rVarArr[i] == null || !zArr[i]) {
                b1 b1Var = b1VarArr[i];
                if (b1Var instanceof i) {
                    ((i) b1Var).H(this);
                } else if (b1Var instanceof i.a) {
                    ((i.a) b1Var).b();
                }
                b1VarArr[i] = null;
            }
        }
    }

    private void D(r[] rVarArr, b1[] b1VarArr, int[] iArr) {
        boolean z;
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            if ((b1Var instanceof s) || (b1Var instanceof i.a)) {
                int iT = t(i, iArr);
                if (iT == -1) {
                    z = b1VarArr[i] instanceof s;
                } else {
                    b1 b1Var2 = b1VarArr[i];
                    z = (b1Var2 instanceof i.a) && ((i.a) b1Var2).a == b1VarArr[iT];
                }
                if (!z) {
                    b1 b1Var3 = b1VarArr[i];
                    if (b1Var3 instanceof i.a) {
                        ((i.a) b1Var3).b();
                    }
                    b1VarArr[i] = null;
                }
            }
        }
    }

    private void E(r[] rVarArr, b1[] b1VarArr, boolean[] zArr, long j, int[] iArr) {
        for (int i = 0; i < rVarArr.length; i++) {
            r rVar = rVarArr[i];
            if (rVar != null) {
                b1 b1Var = b1VarArr[i];
                if (b1Var == null) {
                    zArr[i] = true;
                    a aVar = this.k[iArr[i]];
                    int i2 = aVar.c;
                    if (i2 == 0) {
                        b1VarArr[i] = l(aVar, rVar, j);
                    } else if (i2 == 2) {
                        b1VarArr[i] = new e(this.y.get(aVar.d), rVar.getTrackGroup().a(0), this.w.d);
                    }
                } else if (b1Var instanceof i) {
                    ((androidx.media3.exoplayer.dash.a) ((i) b1Var).u()).b(rVar);
                }
            }
        }
        for (int i3 = 0; i3 < rVarArr.length; i3++) {
            if (b1VarArr[i3] == null && rVarArr[i3] != null) {
                a aVar2 = this.k[iArr[i3]];
                if (aVar2.c == 1) {
                    int iT = t(i3, iArr);
                    if (iT == -1) {
                        b1VarArr[i3] = new s();
                    } else {
                        b1VarArr[i3] = ((i) b1VarArr[iT]).K(j, aVar2.b);
                    }
                }
            }
        }
    }

    private static void j(List<p6.f> list, e0[] e0VarArr, a[] aVarArr, int i) {
        int i2 = 0;
        while (i2 < list.size()) {
            p6.f fVar = list.get(i2);
            e0VarArr[i] = new e0(fVar.a() + ":" + i2, new androidx.media3.common.a.b().j0(fVar.a()).y0("application/x-emsg").P());
            aVarArr[i] = a.c(i2);
            i2++;
            i++;
        }
    }

    private static int k(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0031a interfaceC0031a, List<p6.a> list, int[][] iArr, int i, boolean[] zArr, androidx.media3.common.a[][] aVarArr, e0[] e0VarArr, a[] aVarArr2) {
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
                androidx.media3.common.a aVar = ((p6.j) arrayList.get(i11)).b;
                aVarArr3[i11] = aVar.b().X(uVar.b(aVar)).P();
            }
            p6.a aVar2 = list.get(iArr2[0]);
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
            x(interfaceC0031a, aVarArr3);
            e0VarArr[i5] = new e0(string, aVarArr3);
            aVarArr2[i5] = a.d(aVar2.b, iArr2, i5, i12, i2);
            if (i12 != -1) {
                String str = string + ":emsg";
                e0VarArr[i12] = new e0(str, new androidx.media3.common.a.b().j0(str).y0("application/x-emsg").P());
                aVarArr2[i12] = a.b(iArr2, i5);
            }
            if (i2 != -1) {
                aVarArr2[i2] = a.a(iArr2, i5, v0.t(aVarArr[i4]));
                x(interfaceC0031a, aVarArr[i4]);
                e0VarArr[i2] = new e0(string + ":cc", aVarArr[i4]);
            }
            i4++;
            i5 = i3;
        }
        return i5;
    }

    private i<androidx.media3.exoplayer.dash.a> l(a aVar, r rVar, long j) {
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
        v0<androidx.media3.common.a> v0VarY = i4 != -1 ? this.k[i4].h : v0.y();
        int size = i + v0VarY.size();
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
        for (int i5 = 0; i5 < v0VarY.size(); i5++) {
            androidx.media3.common.a aVar2 = (androidx.media3.common.a) v0VarY.get(i5);
            aVarArr[i2] = aVar2;
            iArr[i2] = 3;
            arrayList.add(aVar2);
            i2++;
        }
        f.c cVarK = (this.w.d && z) ? this.m.k() : null;
        androidx.media3.exoplayer.dash.a aVarE = this.b.e(this.h, this.w, this.f, this.x, aVar.a, rVar, aVar.b, this.g, z, arrayList, cVarK, this.c, this.q, null);
        f.c cVar = cVarK;
        int i10 = aVar.b;
        f7.b bVar = this.i;
        u uVar = this.d;
        t.a aVar3 = this.p;
        k kVar = this.e;
        l0.a aVar4 = this.o;
        boolean z2 = this.z;
        z<g7.a> zVar = this.r;
        i<androidx.media3.exoplayer.dash.a> iVar = new i<>(i10, iArr, aVarArr, aVarE, this, bVar, j, uVar, aVar3, kVar, aVar4, z2, zVar != null ? (g7.a) zVar.get() : null);
        synchronized (this) {
            this.n.put(iVar, cVar);
        }
        return iVar;
    }

    private static Pair<l1, a[]> m(u uVar, androidx.media3.exoplayer.dash.a.InterfaceC0031a interfaceC0031a, List<p6.a> list, List<p6.f> list2) {
        int[][] iArrS = s(list);
        int length = iArrS.length;
        boolean[] zArr = new boolean[length];
        androidx.media3.common.a[][] aVarArr = new androidx.media3.common.a[length][];
        int iW = w(length, list, iArrS, zArr, aVarArr) + length + list2.size();
        e0[] e0VarArr = new e0[iW];
        a[] aVarArr2 = new a[iW];
        j(list2, e0VarArr, aVarArr2, k(uVar, interfaceC0031a, list, iArrS, length, zArr, aVarArr, e0VarArr, aVarArr2));
        return Pair.create(new l1(e0VarArr), aVarArr2);
    }

    private static boolean n(p6.a aVar, p6.a aVar2) {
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

    private static p6.e o(List<p6.e> list) {
        return p(list, "urn:mpeg:dash:adaptation-set-switching:2016");
    }

    private static p6.e p(List<p6.e> list, String str) {
        for (int i = 0; i < list.size(); i++) {
            p6.e eVar = list.get(i);
            if (str.equals(eVar.a)) {
                return eVar;
            }
        }
        return null;
    }

    private static p6.e q(List<p6.e> list) {
        return p(list, "http://dashif.org/guidelines/trickmode");
    }

    private static androidx.media3.common.a[] r(List<p6.a> list, int[] iArr) {
        for (int i : iArr) {
            p6.a aVar = list.get(i);
            List<p6.e> list2 = list.get(i).d;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                p6.e eVar = list2.get(i2);
                if ("urn:scte:dash:cc:cea-608:2015".equals(eVar.a)) {
                    return A(eVar, B, new androidx.media3.common.a.b().y0("application/cea-608").j0(aVar.a + ":cea608").P());
                }
                if ("urn:scte:dash:cc:cea-708:2015".equals(eVar.a)) {
                    return A(eVar, C, new androidx.media3.common.a.b().y0("application/cea-708").j0(aVar.a + ":cea708").P());
                }
            }
        }
        return new androidx.media3.common.a[0];
    }

    private static int[][] s(List<p6.a> list) {
        p6.e eVarO;
        Integer num;
        int size = list.size();
        HashMap mapV = q1.v(size);
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i = 0; i < size; i++) {
            mapV.put(Long.valueOf(list.get(i).a), Integer.valueOf(i));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i));
            arrayList.add(arrayList2);
            sparseArray.put(i, arrayList2);
        }
        for (int i2 = 0; i2 < size; i2++) {
            p6.a aVar = list.get(i2);
            p6.e eVarQ = q(aVar.e);
            if (eVarQ == null) {
                eVarQ = q(aVar.f);
            }
            int iIntValue = (eVarQ == null || (num = (Integer) mapV.get(Long.valueOf(Long.parseLong(eVarQ.b)))) == null || !n(aVar, list.get(num.intValue()))) ? i2 : num.intValue();
            if (iIntValue == i2 && (eVarO = o(aVar.f)) != null) {
                for (String str : q0.s1(eVarO.b, ",")) {
                    Integer num2 = (Integer) mapV.get(Long.valueOf(Long.parseLong(str)));
                    if (num2 != null && n(aVar, list.get(num2.intValue()))) {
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

    private int t(int i, int[] iArr) {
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

    private int[] u(r[] rVarArr) {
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

    private static boolean v(List<p6.a> list, int[] iArr) {
        for (int i : iArr) {
            List<p6.j> list2 = list.get(i).c;
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).e.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static int w(int i, List<p6.a> list, int[][] iArr, boolean[] zArr, androidx.media3.common.a[][] aVarArr) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (v(list, iArr[i3])) {
                zArr[i3] = true;
                i2++;
            }
            androidx.media3.common.a[] aVarArrR = r(list, iArr[i3]);
            aVarArr[i3] = aVarArrR;
            if (aVarArrR.length != 0) {
                i2++;
            }
        }
        return i2;
    }

    private static void x(androidx.media3.exoplayer.dash.a.InterfaceC0031a interfaceC0031a, androidx.media3.common.a[] aVarArr) {
        for (int i = 0; i < aVarArr.length; i++) {
            aVarArr[i] = interfaceC0031a.d(aVarArr[i]);
        }
    }

    private static i<androidx.media3.exoplayer.dash.a>[] y(int i) {
        return new i[i];
    }

    public void B() {
        this.m.o();
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            iVar.H(this);
        }
        this.s = null;
    }

    public void F(p6.c cVar, int i) {
        this.w = cVar;
        this.x = i;
        this.m.q(cVar);
        i<androidx.media3.exoplayer.dash.a>[] iVarArr = this.t;
        if (iVarArr != null) {
            for (i<androidx.media3.exoplayer.dash.a> iVar : iVarArr) {
                ((androidx.media3.exoplayer.dash.a) iVar.u()).c(cVar, i);
            }
            this.s.d(this);
        }
        this.y = cVar.c(i).d;
        for (e eVar : this.u) {
            for (p6.f fVar : this.y) {
                if (fVar.a().equals(eVar.a())) {
                    eVar.c(fVar, cVar.d && i == cVar.d() - 1);
                    break;
                }
            }
        }
    }

    @Override // b7.c0
    public long a(long j, d0 d0Var) {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            if (iVar.a == 2) {
                return iVar.a(j, d0Var);
            }
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public boolean b(k1 k1Var) {
        return this.v.b(k1Var);
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.s = aVar;
        aVar.f(this);
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            iVar.discardBuffer(j, z);
        }
    }

    @Override // c7.i.b
    public synchronized void e(i<androidx.media3.exoplayer.dash.a> iVar) {
        f.c cVarRemove = this.n.remove(iVar);
        if (cVarRemove != null) {
            cVarRemove.o();
        }
    }

    @Override // b7.c0
    public long g(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        int[] iArrU = u(rVarArr);
        C(rVarArr, zArr, b1VarArr);
        D(rVarArr, b1VarArr, iArrU);
        E(rVarArr, b1VarArr, zArr2, j, iArrU);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (b1 b1Var : b1VarArr) {
            if (b1Var instanceof i) {
                arrayList.add((i) b1Var);
            } else if (b1Var instanceof e) {
                arrayList2.add((e) b1Var);
            }
        }
        i<androidx.media3.exoplayer.dash.a>[] iVarArrY = y(arrayList.size());
        this.t = iVarArrY;
        arrayList.toArray(iVarArrY);
        e[] eVarArr = new e[arrayList2.size()];
        this.u = eVarArr;
        arrayList2.toArray(eVarArr);
        this.v = this.l.a(arrayList, n1.o(arrayList, new com.google.common.base.k() { // from class: androidx.media3.exoplayer.dash.b
            public final Object apply(Object obj) {
                return v0.z(Integer.valueOf(((i) obj).a));
            }
        }));
        if (this.z) {
            this.z = false;
            this.A = j;
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return this.v.getBufferedPositionUs();
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return this.v.getNextLoadPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return this.j;
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.v.isLoading();
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        this.h.maybeThrowError();
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            if (iVar.p()) {
                return this.A;
            }
        }
        return -9223372036854775807L;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            if (!iVar.isLoading()) {
                iVar.t(this.w.f(this.x));
            }
        }
        this.v.reevaluateBuffer(j);
    }

    @Override // b7.c0
    public long seekToUs(long j) throws Throwable {
        for (i<androidx.media3.exoplayer.dash.a> iVar : this.t) {
            iVar.J(j);
        }
        for (e eVar : this.u) {
            eVar.b(j);
        }
        return j;
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void d(i<androidx.media3.exoplayer.dash.a> iVar) {
        this.s.d(this);
    }
}
