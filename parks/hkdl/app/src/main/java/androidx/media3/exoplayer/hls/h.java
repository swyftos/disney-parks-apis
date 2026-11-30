package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.trackselection.r;
import c6.d0;
import com.google.common.base.p;
import com.google.common.base.w;
import com.google.common.collect.j0;
import com.google.common.collect.u0;
import g6.k2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import l6.t;
import l6.u;
import x5.e0;
import x5.v;
import z5.t0;
import z6.b1;
import z6.c0;
import z6.c1;
import z6.l0;
import z6.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class h implements c0, o6.l.b {
    private c1 A;
    private final m6.f a;
    private final o6.l b;
    private final m6.e c;
    private final d0 d;
    private final u e;
    private final t.a f;
    private final androidx.media3.exoplayer.upstream.k g;
    private final l0.a h;
    private final androidx.media3.exoplayer.upstream.b i;
    private final z6.j l;
    private final boolean m;
    private final int n;
    private final boolean o;
    private final k2 p;
    private final long r;
    private final w<androidx.media3.exoplayer.util.b> s;
    private c0.a t;
    private int u;
    private l1 v;
    private int z;
    private final m.b q = new b();
    private final IdentityHashMap<b1, Integer> j = new IdentityHashMap<>();
    private final m6.k k = new m6.k();
    private m[] w = new m[0];
    private m[] x = new m[0];
    private int[][] y = new int[0][];

    private class b implements m.b {
        private b() {
        }

        @Override // androidx.media3.exoplayer.hls.m.b
        public void a() {
            if (h.k(h.this) > 0) {
                return;
            }
            int i = 0;
            for (m mVar : h.this.w) {
                i += mVar.q().a;
            }
            e0[] e0VarArr = new e0[i];
            int i2 = 0;
            for (m mVar2 : h.this.w) {
                int i3 = mVar2.q().a;
                int i4 = 0;
                while (i4 < i3) {
                    e0VarArr[i2] = mVar2.q().b(i4);
                    i4++;
                    i2++;
                }
            }
            h.this.v = new l1(e0VarArr);
            h.this.t.i(h.this);
        }

        @Override // z6.c1.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void k(m mVar) {
            h.this.t.k(h.this);
        }

        @Override // androidx.media3.exoplayer.hls.m.b
        public void n(Uri uri) {
            h.this.b.g(uri);
        }
    }

    public h(m6.f fVar, o6.l lVar, m6.e eVar, d0 d0Var, androidx.media3.exoplayer.upstream.e eVar2, u uVar, t.a aVar, androidx.media3.exoplayer.upstream.k kVar, l0.a aVar2, androidx.media3.exoplayer.upstream.b bVar, z6.j jVar, boolean z, int i, boolean z2, k2 k2Var, long j, w<androidx.media3.exoplayer.util.b> wVar) {
        this.a = fVar;
        this.b = lVar;
        this.c = eVar;
        this.d = d0Var;
        this.e = uVar;
        this.f = aVar;
        this.g = kVar;
        this.h = aVar2;
        this.i = bVar;
        this.l = jVar;
        this.m = z;
        this.n = i;
        this.o = z2;
        this.p = k2Var;
        this.r = j;
        this.s = wVar;
        this.A = jVar.empty();
    }

    private m A(String str, int i, Uri[] uriArr, androidx.media3.common.a[] aVarArr, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, Map<String, DrmInitData> map, long j) {
        c cVar = new c(this.a, this.b, uriArr, aVarArr, this.c, this.d, this.k, this.r, list, this.p, null);
        m.b bVar = this.q;
        androidx.media3.exoplayer.upstream.b bVar2 = this.i;
        u uVar = this.e;
        t.a aVar2 = this.f;
        androidx.media3.exoplayer.upstream.k kVar = this.g;
        l0.a aVar3 = this.h;
        int i2 = this.n;
        w<androidx.media3.exoplayer.util.b> wVar = this.s;
        return new m(str, i, bVar, cVar, map, bVar2, j, aVar, uVar, aVar2, kVar, aVar3, i2, wVar != null ? (androidx.media3.exoplayer.util.b) wVar.get() : null);
    }

    private static androidx.media3.common.a B(androidx.media3.common.a aVar, androidx.media3.common.a aVar2, boolean z) {
        x5.u uVar;
        int i;
        String str;
        String str2;
        List list;
        int i2;
        int i3;
        String str3;
        List listW = j0.w();
        if (aVar2 != null) {
            str2 = aVar2.k;
            uVar = aVar2.l;
            i2 = aVar2.G;
            i = aVar2.e;
            i3 = aVar2.f;
            str = aVar2.d;
            str3 = aVar2.b;
            list = aVar2.c;
        } else {
            String strT = t0.T(aVar.k, 1);
            uVar = aVar.l;
            if (z) {
                i2 = aVar.G;
                i = aVar.e;
                i3 = aVar.f;
                str = aVar.d;
                str3 = aVar.b;
                str2 = strT;
                list = aVar.c;
            } else {
                i = 0;
                str = null;
                str2 = strT;
                list = listW;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        return new androidx.media3.common.a.b().j0(aVar.a).l0(str3).m0(list).W(aVar.n).y0(v.g(str2)).U(str2).r0(uVar).S(z ? aVar.h : -1).t0(z ? aVar.i : -1).T(i2).A0(i).w0(i3).n0(str).P();
    }

    private static Map<String, DrmInitData> C(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            DrmInitData drmInitDataG = list.get(i);
            String str = drmInitDataG.c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i2);
                if (TextUtils.equals(drmInitData.c, str)) {
                    drmInitDataG = drmInitDataG.g(drmInitData);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            map.put(str, drmInitDataG);
        }
        return map;
    }

    private static androidx.media3.common.a D(androidx.media3.common.a aVar) {
        String strT = t0.T(aVar.k, 2);
        return new androidx.media3.common.a.b().j0(aVar.a).l0(aVar.b).m0(aVar.c).W(aVar.n).y0(v.g(strT)).U(strT).r0(aVar.l).S(aVar.h).t0(aVar.i).F0(aVar.v).h0(aVar.w).f0(aVar.z).A0(aVar.e).w0(aVar.f).P();
    }

    static /* synthetic */ int k(h hVar) {
        int i = hVar.u - 1;
        hVar.u = i;
        return i;
    }

    private void t(long j, List<o6.h.a> list, List<m> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z = true;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    if (Objects.equals(str, list.get(i2).d)) {
                        o6.h.a aVar = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(aVar.a);
                        arrayList2.add(aVar.b);
                        z &= t0.S(aVar.b.k, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                m mVarA = A(str2, 1, (Uri[]) arrayList.toArray((Uri[]) t0.j(new Uri[0])), (androidx.media3.common.a[]) arrayList2.toArray(new androidx.media3.common.a[0]), null, Collections.EMPTY_LIST, map, j);
                list3.add(com.google.common.primitives.g.p(arrayList3));
                list2.add(mVarA);
                if (this.m && z) {
                    mVarA.j0(new e0[]{new e0(str2, (androidx.media3.common.a[]) arrayList2.toArray(new androidx.media3.common.a[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void v(o6.h hVar, long j, List<m> list, List<int[]> list2, Map<String, DrmInitData> map) {
        int i;
        boolean z;
        boolean z2;
        int size = hVar.e.size();
        int[] iArr = new int[size];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < hVar.e.size(); i4++) {
            androidx.media3.common.a aVar = hVar.e.get(i4).b;
            if (aVar.w > 0 || t0.T(aVar.k, 2) != null) {
                iArr[i4] = 2;
                i2++;
            } else if (t0.T(aVar.k, 1) != null) {
                iArr[i4] = 1;
                i3++;
            } else {
                iArr[i4] = -1;
            }
        }
        if (i2 > 0) {
            i = i2;
            z2 = false;
            z = true;
        } else if (i3 < size) {
            i = size - i3;
            z = false;
            z2 = true;
        } else {
            i = size;
            z = false;
            z2 = false;
        }
        Uri[] uriArr = new Uri[i];
        androidx.media3.common.a[] aVarArr = new androidx.media3.common.a[i];
        int[] iArr2 = new int[i];
        int i5 = 0;
        for (int i10 = 0; i10 < hVar.e.size(); i10++) {
            if ((!z || iArr[i10] == 2) && (!z2 || iArr[i10] != 1)) {
                o6.h.b bVar = hVar.e.get(i10);
                uriArr[i5] = bVar.a;
                aVarArr[i5] = bVar.b;
                iArr2[i5] = i10;
                i5++;
            }
        }
        String str = aVarArr[0].k;
        int iS = t0.S(str, 2);
        int iS2 = t0.S(str, 1);
        boolean z3 = (iS2 == 1 || (iS2 == 0 && hVar.g.isEmpty())) && iS <= 1 && iS2 + iS > 0;
        m mVarA = A("main", (z || iS2 <= 0) ? 0 : 1, uriArr, aVarArr, hVar.j, hVar.k, map, j);
        list.add(mVarA);
        list2.add(iArr2);
        if (this.m && z3) {
            ArrayList arrayList = new ArrayList();
            if (iS > 0) {
                androidx.media3.common.a[] aVarArr2 = new androidx.media3.common.a[i];
                for (int i11 = 0; i11 < i; i11++) {
                    aVarArr2[i11] = D(aVarArr[i11]);
                }
                arrayList.add(new e0("main", aVarArr2));
                if (iS2 > 0 && (hVar.j != null || hVar.g.isEmpty())) {
                    arrayList.add(new e0("main:audio", new androidx.media3.common.a[]{B(aVarArr[0], hVar.j, false)}));
                }
                List<androidx.media3.common.a> list3 = hVar.k;
                if (list3 != null) {
                    for (int i12 = 0; i12 < list3.size(); i12++) {
                        arrayList.add(new e0("main:cc:" + i12, new androidx.media3.common.a[]{this.a.d(list3.get(i12))}));
                    }
                }
            } else {
                androidx.media3.common.a[] aVarArr3 = new androidx.media3.common.a[i];
                for (int i13 = 0; i13 < i; i13++) {
                    aVarArr3[i13] = B(aVarArr[i13], hVar.j, true);
                }
                arrayList.add(new e0("main", aVarArr3));
            }
            e0 e0Var = new e0("main:id3", new androidx.media3.common.a[]{new androidx.media3.common.a.b().j0("ID3").y0("application/id3").P()});
            arrayList.add(e0Var);
            mVarA.j0((e0[]) arrayList.toArray(new e0[0]), 0, arrayList.indexOf(e0Var));
        }
    }

    private void y(long j) {
        List<o6.h.a> list;
        h hVar;
        long j2;
        o6.h hVar2 = (o6.h) p.s(this.b.f());
        Map<String, DrmInitData> mapC = this.o ? C(hVar2.m) : Collections.EMPTY_MAP;
        boolean zIsEmpty = hVar2.e.isEmpty();
        List<o6.h.a> list2 = hVar2.g;
        List<o6.h.a> list3 = hVar2.h;
        this.u = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (zIsEmpty) {
            list = list2;
            hVar = this;
            j2 = j;
        } else {
            v(hVar2, j, arrayList, arrayList2, mapC);
            arrayList = arrayList;
            j2 = j;
            list = list2;
            hVar = this;
        }
        hVar.t(j2, list, arrayList, arrayList2, mapC);
        hVar.z = arrayList.size();
        hVar.z(j2, list3, arrayList, arrayList2, mapC);
        hVar.w = (m[]) arrayList.toArray(new m[0]);
        hVar.y = (int[][]) arrayList2.toArray(new int[0][]);
        hVar.u = hVar.w.length;
        for (int i = 0; i < hVar.z; i++) {
            hVar.w[i].s0(true);
        }
        for (m mVar : hVar.w) {
            mVar.E();
        }
        hVar.x = hVar.w;
    }

    private void z(long j, List<o6.h.a> list, List<m> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        List<o6.h.a> list4 = list;
        ArrayList arrayList = new ArrayList(list4.size());
        ArrayList arrayList2 = new ArrayList(list4.size());
        ArrayList arrayList3 = new ArrayList(list4.size());
        HashSet hashSet = new HashSet();
        int i = 0;
        int i2 = 0;
        while (i2 < list4.size()) {
            String str = list4.get(i2).d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                for (int i3 = i; i3 < list4.size(); i3++) {
                    if (Objects.equals(str, list4.get(i3).d)) {
                        o6.h.a aVar = list4.get(i3);
                        arrayList3.add(Integer.valueOf(i3));
                        arrayList.add(aVar.a);
                        arrayList2.add(aVar.b);
                    }
                }
                String str2 = "subtitle:" + str;
                androidx.media3.common.a[] aVarArr = (androidx.media3.common.a[]) arrayList2.toArray(new androidx.media3.common.a[i]);
                m mVarA = A(str2, 3, (Uri[]) arrayList.toArray((Uri[]) t0.j(new Uri[i])), aVarArr, null, j0.w(), map, j);
                list3.add(com.google.common.primitives.g.p(arrayList3));
                list2.add(mVarA);
                int length = aVarArr.length;
                androidx.media3.common.a[] aVarArr2 = new androidx.media3.common.a[length];
                for (int i4 = i; i4 < length; i4++) {
                    aVarArr2[i4] = this.a.d(aVarArr[i4]);
                }
                i = 0;
                mVarA.j0(new e0[]{new e0(str2, aVarArr2)}, 0, new int[0]);
            }
            i2++;
            list4 = list;
        }
    }

    public void E() {
        this.b.h(this);
        for (m mVar : this.w) {
            mVar.l0();
        }
        this.t = null;
    }

    @Override // o6.l.b
    public void a() {
        for (m mVar : this.w) {
            mVar.h0();
        }
        this.t.k(this);
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.A.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        for (m mVar : this.x) {
            if (mVar.V()) {
                return mVar.c(j, l0Var);
            }
        }
        return j;
    }

    @Override // o6.l.b
    public boolean d(Uri uri, androidx.media3.exoplayer.upstream.k.c cVar, boolean z) {
        boolean zG0 = true;
        for (m mVar : this.w) {
            zG0 &= mVar.g0(uri, cVar, z);
        }
        this.t.k(this);
        return zG0;
    }

    @Override // z6.c0, z6.c1
    public long e() {
        return this.A.e();
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        this.A.f(j);
    }

    @Override // z6.c0, z6.c1
    public boolean g(k1 k1Var) {
        if (this.v != null) {
            return this.A.g(k1Var);
        }
        for (m mVar : this.w) {
            mVar.E();
        }
        return false;
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return this.A.h();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    @Override // z6.c0
    public List<StreamKey> j(List<r> list) {
        int[] iArr;
        l1 l1VarQ;
        int iP;
        int i;
        o6.h hVar = (o6.h) p.s(this.b.f());
        boolean zIsEmpty = hVar.e.isEmpty();
        boolean z = !zIsEmpty;
        int i2 = 0;
        if (zIsEmpty) {
            iArr = new int[0];
            l1VarQ = l1.d;
            iP = 0;
        } else {
            m mVar = this.w[0];
            iArr = this.y[0];
            l1VarQ = mVar.q();
            iP = mVar.P();
        }
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        for (r rVar : list) {
            e0 trackGroup = rVar.getTrackGroup();
            int iD = l1VarQ.d(trackGroup);
            if (iD == -1) {
                ?? r14 = z;
                i = i2;
                while (true) {
                    m[] mVarArr = this.w;
                    if (r14 >= mVarArr.length) {
                        break;
                    }
                    l1 l1VarQ2 = mVarArr[r14].q();
                    int iD2 = l1VarQ2.d(trackGroup);
                    if (iD2 != -1) {
                        int i3 = l1VarQ2.b(iD2).c != 1 ? 2 : 1;
                        int[] iArr2 = this.y[r14];
                        for (int i4 = i; i4 < rVar.length(); i4++) {
                            arrayList.add(new StreamKey(i3, iArr2[rVar.getIndexInTrackGroup(i4)]));
                        }
                        break;
                    }
                    r14++;
                }
            } else if (iD == iP) {
                for (int i5 = i2; i5 < rVar.length(); i5++) {
                    arrayList.add(new StreamKey(i2, iArr[rVar.getIndexInTrackGroup(i5)]));
                }
                i = i2;
                z3 = true;
            } else {
                i = i2;
                z2 = true;
            }
            i2 = i;
        }
        int i10 = i2;
        if (z2 && !z3) {
            int i11 = iArr[i10];
            int i12 = hVar.e.get(i11).b.j;
            for (int i13 = 1; i13 < iArr.length; i13++) {
                int i14 = hVar.e.get(iArr[i13]).b.j;
                if (i14 < i12) {
                    i11 = iArr[i13];
                    i12 = i14;
                }
            }
            arrayList.add(new StreamKey(i10, i11));
        }
        return arrayList;
    }

    @Override // z6.c0
    public long l(long j) {
        m[] mVarArr = this.x;
        if (mVarArr.length > 0) {
            boolean zO0 = mVarArr[0].o0(j, false);
            int i = 1;
            while (true) {
                m[] mVarArr2 = this.x;
                if (i >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i].o0(j, zO0);
                i++;
            }
            if (zO0) {
                this.k.b();
            }
        }
        return j;
    }

    @Override // z6.c0
    public long m() {
        return -9223372036854775807L;
    }

    @Override // z6.c0
    public l1 q() {
        return (l1) p.s(this.v);
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.t = aVar;
        this.b.b(this);
        y(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    @Override // z6.c0
    public void u() throws x5.w, IOException {
        for (m mVar : this.w) {
            mVar.u();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    @Override // z6.c0
    public long w(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        int[] iArr = new int[rVarArr.length];
        int[] iArr2 = new int[rVarArr.length];
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            iArr[i] = b1Var == null ? -1 : this.j.get(b1Var).intValue();
            iArr2[i] = -1;
            r rVar = rVarArr[i];
            if (rVar != null) {
                e0 trackGroup = rVar.getTrackGroup();
                int i2 = 0;
                while (true) {
                    m[] mVarArr = this.w;
                    if (i2 >= mVarArr.length) {
                        break;
                    }
                    if (mVarArr[i2].q().d(trackGroup) != -1) {
                        iArr2[i] = i2;
                        break;
                    }
                    i2++;
                }
            }
        }
        this.j.clear();
        int length = rVarArr.length;
        b1[] b1VarArr2 = new b1[length];
        b1[] b1VarArr3 = new b1[rVarArr.length];
        r[] rVarArr2 = new r[rVarArr.length];
        m[] mVarArr2 = new m[this.w.length];
        int i3 = 0;
        int i4 = 0;
        boolean z = false;
        while (i3 < this.w.length) {
            for (int i5 = 0; i5 < rVarArr.length; i5++) {
                r rVar2 = null;
                b1VarArr3[i5] = iArr[i5] == i3 ? b1VarArr[i5] : null;
                if (iArr2[i5] == i3) {
                    rVar2 = rVarArr[i5];
                }
                rVarArr2[i5] = rVar2;
            }
            m mVar = this.w[i3];
            int[] iArr3 = iArr;
            int i10 = i3;
            int i11 = i4;
            boolean zP0 = mVar.p0(rVarArr2, zArr, b1VarArr3, zArr2, j, z);
            boolean z2 = false;
            for (int i12 = 0; i12 < rVarArr.length; i12++) {
                b1 b1Var2 = b1VarArr3[i12];
                if (iArr2[i12] == i10) {
                    p.s(b1Var2);
                    b1VarArr2[i12] = b1Var2;
                    this.j.put(b1Var2, Integer.valueOf(i10));
                    z2 = true;
                } else if (iArr3[i12] == i10) {
                    p.y(b1Var2 == null);
                }
            }
            if (z2) {
                mVarArr2[i11] = mVar;
                i4 = i11 + 1;
                if (i11 == 0) {
                    mVar.s0(true);
                    if (zP0) {
                        this.k.b();
                        z = true;
                    } else {
                        m[] mVarArr3 = this.x;
                        if (mVarArr3.length == 0 || mVar != mVarArr3[0]) {
                            this.k.b();
                            z = true;
                        }
                    }
                } else {
                    mVar.s0(i10 < this.z);
                }
            } else {
                i4 = i11;
            }
            i3 = i10 + 1;
            iArr = iArr3;
        }
        System.arraycopy(b1VarArr2, 0, b1VarArr, 0, length);
        m[] mVarArr4 = (m[]) t0.a1(mVarArr2, i4);
        this.x = mVarArr4;
        List<? extends c1> listT = j0.t(mVarArr4);
        this.A = this.l.a(listT, u0.n(listT, new com.google.common.base.h() { // from class: androidx.media3.exoplayer.hls.g
            public final Object apply(Object obj) {
                return ((m) obj).q().c();
            }
        }));
        return j;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        for (m mVar : this.x) {
            mVar.x(j, z);
        }
    }
}
