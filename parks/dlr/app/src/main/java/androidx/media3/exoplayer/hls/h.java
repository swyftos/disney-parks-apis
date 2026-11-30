package androidx.media3.exoplayer.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import androidx.media3.exoplayer.k1;
import b7.b1;
import b7.c0;
import b7.c1;
import b7.l0;
import b7.l1;
import com.google.common.base.s;
import com.google.common.base.z;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import e6.e0;
import e6.q;
import e6.v;
import e7.r;
import h6.q0;
import j6.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import l6.d0;
import m6.k2;
import q6.t;
import q6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class h implements c0, s6.l.b {
    private c1 A;
    private final r6.f a;
    private final s6.l b;
    private final r6.e c;
    private final x d;
    private final u e;
    private final t.a f;
    private final f7.k g;
    private final l0.a h;
    private final f7.b i;
    private final b7.j l;
    private final boolean m;
    private final int n;
    private final boolean o;
    private final k2 p;
    private final long r;
    private final z<g7.a> s;
    private c0.a t;
    private int u;
    private l1 v;
    private int z;
    private final m.b q = new b();
    private final IdentityHashMap<b1, Integer> j = new IdentityHashMap<>();
    private final r6.k k = new r6.k();
    private m[] w = new m[0];
    private m[] x = new m[0];
    private int[][] y = new int[0][];

    private class b implements m.b {
        private b() {
        }

        @Override // b7.c1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void d(m mVar) {
            h.this.t.d(h.this);
        }

        @Override // androidx.media3.exoplayer.hls.m.b
        public void h(Uri uri) {
            h.this.b.j(uri);
        }

        @Override // androidx.media3.exoplayer.hls.m.b
        public void onPrepared() {
            if (h.h(h.this) > 0) {
                return;
            }
            int i = 0;
            for (m mVar : h.this.w) {
                i += mVar.getTrackGroups().a;
            }
            e0[] e0VarArr = new e0[i];
            int i2 = 0;
            for (m mVar2 : h.this.w) {
                int i3 = mVar2.getTrackGroups().a;
                int i4 = 0;
                while (i4 < i3) {
                    e0VarArr[i2] = mVar2.getTrackGroups().b(i4);
                    i4++;
                    i2++;
                }
            }
            h.this.v = new l1(e0VarArr);
            h.this.t.f(h.this);
        }
    }

    public h(r6.f fVar, s6.l lVar, r6.e eVar, x xVar, f7.e eVar2, u uVar, t.a aVar, f7.k kVar, l0.a aVar2, f7.b bVar, b7.j jVar, boolean z, int i, boolean z2, k2 k2Var, long j, z<g7.a> zVar) {
        this.a = fVar;
        this.b = lVar;
        this.c = eVar;
        this.d = xVar;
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
        this.s = zVar;
        this.A = jVar.empty();
    }

    static /* synthetic */ int h(h hVar) {
        int i = hVar.u - 1;
        hVar.u = i;
        return i;
    }

    private void m(long j, List<s6.h.a> list, List<m> list2, List<int[]> list3, Map<String, DrmInitData> map) {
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
                        s6.h.a aVar = list.get(i2);
                        arrayList3.add(Integer.valueOf(i2));
                        arrayList.add(aVar.a);
                        arrayList2.add(aVar.b);
                        z &= q0.S(aVar.b.k, 1) == 1;
                    }
                }
                String str2 = "audio:" + str;
                m mVarQ = q(str2, 1, (Uri[]) arrayList.toArray((Uri[]) q0.j(new Uri[0])), (androidx.media3.common.a[]) arrayList2.toArray(new androidx.media3.common.a[0]), null, Collections.EMPTY_LIST, map, j);
                list3.add(com.google.common.primitives.g.p(arrayList3));
                list2.add(mVarQ);
                if (this.m && z) {
                    mVarQ.V(new e0[]{new e0(str2, (androidx.media3.common.a[]) arrayList2.toArray(new androidx.media3.common.a[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void n(s6.h hVar, long j, List<m> list, List<int[]> list2, Map<String, DrmInitData> map) {
        int i;
        boolean z;
        boolean z2;
        int size = hVar.e.size();
        int[] iArr = new int[size];
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < hVar.e.size(); i4++) {
            androidx.media3.common.a aVar = hVar.e.get(i4).b;
            if (aVar.w > 0 || q0.T(aVar.k, 2) != null) {
                iArr[i4] = 2;
                i2++;
            } else if (q0.T(aVar.k, 1) != null) {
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
                s6.h.b bVar = hVar.e.get(i10);
                uriArr[i5] = bVar.a;
                aVarArr[i5] = bVar.b;
                iArr2[i5] = i10;
                i5++;
            }
        }
        String str = aVarArr[0].k;
        int iS = q0.S(str, 2);
        int iS2 = q0.S(str, 1);
        boolean z3 = (iS2 == 1 || (iS2 == 0 && hVar.g.isEmpty())) && iS <= 1 && iS2 + iS > 0;
        m mVarQ = q("main", (z || iS2 <= 0) ? 0 : 1, uriArr, aVarArr, hVar.j, hVar.k, map, j);
        list.add(mVarQ);
        list2.add(iArr2);
        if (this.m && z3) {
            ArrayList arrayList = new ArrayList();
            if (iS > 0) {
                androidx.media3.common.a[] aVarArr2 = new androidx.media3.common.a[i];
                for (int i11 = 0; i11 < i; i11++) {
                    aVarArr2[i11] = t(aVarArr[i11]);
                }
                arrayList.add(new e0("main", aVarArr2));
                if (iS2 > 0 && (hVar.j != null || hVar.g.isEmpty())) {
                    arrayList.add(new e0("main:audio", r(aVarArr[0], hVar.j, false)));
                }
                List<androidx.media3.common.a> list3 = hVar.k;
                if (list3 != null) {
                    for (int i12 = 0; i12 < list3.size(); i12++) {
                        arrayList.add(new e0("main:cc:" + i12, this.a.d(list3.get(i12))));
                    }
                }
            } else {
                androidx.media3.common.a[] aVarArr3 = new androidx.media3.common.a[i];
                for (int i13 = 0; i13 < i; i13++) {
                    aVarArr3[i13] = r(aVarArr[i13], hVar.j, true);
                }
                arrayList.add(new e0("main", aVarArr3));
            }
            e0 e0Var = new e0("main:id3", new androidx.media3.common.a.b().j0("ID3").y0("application/id3").P());
            arrayList.add(e0Var);
            mVarQ.V((e0[]) arrayList.toArray(new e0[0]), 0, arrayList.indexOf(e0Var));
        }
    }

    private void o(long j) {
        List<s6.h.a> list;
        h hVar;
        long j2;
        s6.h hVar2 = (s6.h) s.s(this.b.i());
        Map<String, DrmInitData> mapS = this.o ? s(hVar2.m) : Collections.EMPTY_MAP;
        boolean zIsEmpty = hVar2.e.isEmpty();
        List<s6.h.a> list2 = hVar2.g;
        List<s6.h.a> list3 = hVar2.h;
        this.u = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (zIsEmpty) {
            list = list2;
            hVar = this;
            j2 = j;
        } else {
            n(hVar2, j, arrayList, arrayList2, mapS);
            arrayList = arrayList;
            j2 = j;
            list = list2;
            hVar = this;
        }
        hVar.m(j2, list, arrayList, arrayList2, mapS);
        hVar.z = arrayList.size();
        hVar.p(j2, list3, arrayList, arrayList2, mapS);
        hVar.w = (m[]) arrayList.toArray(new m[0]);
        hVar.y = (int[][]) arrayList2.toArray(new int[0][]);
        hVar.u = hVar.w.length;
        for (int i = 0; i < hVar.z; i++) {
            hVar.w[i].e0(true);
        }
        for (m mVar : hVar.w) {
            mVar.r();
        }
        hVar.x = hVar.w;
    }

    private void p(long j, List<s6.h.a> list, List<m> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        List<s6.h.a> list4 = list;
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
                        s6.h.a aVar = list4.get(i3);
                        arrayList3.add(Integer.valueOf(i3));
                        arrayList.add(aVar.a);
                        arrayList2.add(aVar.b);
                    }
                }
                String str2 = "subtitle:" + str;
                androidx.media3.common.a[] aVarArr = (androidx.media3.common.a[]) arrayList2.toArray(new androidx.media3.common.a[i]);
                m mVarQ = q(str2, 3, (Uri[]) arrayList.toArray((Uri[]) q0.j(new Uri[i])), aVarArr, null, v0.y(), map, j);
                list3.add(com.google.common.primitives.g.p(arrayList3));
                list2.add(mVarQ);
                int length = aVarArr.length;
                androidx.media3.common.a[] aVarArr2 = new androidx.media3.common.a[length];
                for (int i4 = i; i4 < length; i4++) {
                    aVarArr2[i4] = this.a.d(aVarArr[i4]);
                }
                i = 0;
                mVarQ.V(new e0[]{new e0(str2, aVarArr2)}, 0, new int[0]);
            }
            i2++;
            list4 = list;
        }
    }

    private m q(String str, int i, Uri[] uriArr, androidx.media3.common.a[] aVarArr, androidx.media3.common.a aVar, List<androidx.media3.common.a> list, Map<String, DrmInitData> map, long j) {
        c cVar = new c(this.a, this.b, uriArr, aVarArr, this.c, this.d, this.k, this.r, list, this.p, null);
        m.b bVar = this.q;
        f7.b bVar2 = this.i;
        u uVar = this.e;
        t.a aVar2 = this.f;
        f7.k kVar = this.g;
        l0.a aVar3 = this.h;
        int i2 = this.n;
        z<g7.a> zVar = this.s;
        return new m(str, i, bVar, cVar, map, bVar2, j, aVar, uVar, aVar2, kVar, aVar3, i2, zVar != null ? (g7.a) zVar.get() : null);
    }

    private static androidx.media3.common.a r(androidx.media3.common.a aVar, androidx.media3.common.a aVar2, boolean z) {
        e6.u uVar;
        int i;
        String str;
        String str2;
        List<q> list;
        int i2;
        int i3;
        String str3;
        List<q> listY = v0.y();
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
            String strT = q0.T(aVar.k, 1);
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
                list = listY;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        return new androidx.media3.common.a.b().j0(aVar.a).l0(str3).m0(list).W(aVar.n).y0(v.g(str2)).U(str2).r0(uVar).S(z ? aVar.h : -1).t0(z ? aVar.i : -1).T(i2).A0(i).w0(i3).n0(str).P();
    }

    private static Map<String, DrmInitData> s(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i = 0;
        while (i < arrayList.size()) {
            DrmInitData drmInitDataF = list.get(i);
            String str = drmInitDataF.c;
            i++;
            int i2 = i;
            while (i2 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i2);
                if (TextUtils.equals(drmInitData.c, str)) {
                    drmInitDataF = drmInitDataF.f(drmInitData);
                    arrayList.remove(i2);
                } else {
                    i2++;
                }
            }
            map.put(str, drmInitDataF);
        }
        return map;
    }

    private static androidx.media3.common.a t(androidx.media3.common.a aVar) {
        String strT = q0.T(aVar.k, 2);
        return new androidx.media3.common.a.b().j0(aVar.a).l0(aVar.b).m0(aVar.c).W(aVar.n).y0(v.g(strT)).U(strT).r0(aVar.l).S(aVar.h).t0(aVar.i).F0(aVar.v).h0(aVar.w).f0(aVar.z).A0(aVar.e).w0(aVar.f).P();
    }

    @Override // b7.c0
    public long a(long j, d0 d0Var) {
        for (m mVar : this.x) {
            if (mVar.H()) {
                return mVar.a(j, d0Var);
            }
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public boolean b(k1 k1Var) {
        if (this.v != null) {
            return this.A.b(k1Var);
        }
        for (m mVar : this.w) {
            mVar.r();
        }
        return false;
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.t = aVar;
        this.b.b(this);
        o(j);
    }

    @Override // s6.l.b
    public void d() {
        for (m mVar : this.w) {
            mVar.T();
        }
        this.t.d(this);
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        for (m mVar : this.x) {
            mVar.discardBuffer(j, z);
        }
    }

    @Override // s6.l.b
    public boolean e(Uri uri, f7.k.c cVar, boolean z) {
        boolean zS = true;
        for (m mVar : this.w) {
            zS &= mVar.S(uri, cVar, z);
        }
        this.t.d(this);
        return zS;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d8  */
    @Override // b7.c0
    public long g(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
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
                    if (mVarArr[i2].getTrackGroups().d(trackGroup) != -1) {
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
            boolean zB0 = mVar.b0(rVarArr2, zArr, b1VarArr3, zArr2, j, z);
            boolean z2 = false;
            for (int i12 = 0; i12 < rVarArr.length; i12++) {
                b1 b1Var2 = b1VarArr3[i12];
                if (iArr2[i12] == i10) {
                    s.s(b1Var2);
                    b1VarArr2[i12] = b1Var2;
                    this.j.put(b1Var2, Integer.valueOf(i10));
                    z2 = true;
                } else if (iArr3[i12] == i10) {
                    s.y(b1Var2 == null);
                }
            }
            if (z2) {
                mVarArr2[i11] = mVar;
                i4 = i11 + 1;
                if (i11 == 0) {
                    mVar.e0(true);
                    if (zB0) {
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
                    mVar.e0(i10 < this.z);
                }
            } else {
                i4 = i11;
            }
            i3 = i10 + 1;
            iArr = iArr3;
        }
        System.arraycopy(b1VarArr2, 0, b1VarArr, 0, length);
        m[] mVarArr4 = (m[]) q0.a1(mVarArr2, i4);
        this.x = mVarArr4;
        List<? extends c1> listT = v0.t(mVarArr4);
        this.A = this.l.a(listT, n1.o(listT, new com.google.common.base.k() { // from class: androidx.media3.exoplayer.hls.g
            public final Object apply(Object obj) {
                return ((m) obj).getTrackGroups().c();
            }
        }));
        return j;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return this.A.getBufferedPositionUs();
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return this.A.getNextLoadPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return (l1) s.s(this.v);
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.A.isLoading();
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        for (m mVar : this.w) {
            mVar.maybeThrowPrepareError();
        }
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        this.A.reevaluateBuffer(j);
    }

    @Override // b7.c0
    public long seekToUs(long j) {
        m[] mVarArr = this.x;
        if (mVarArr.length > 0) {
            boolean zA0 = mVarArr[0].a0(j, false);
            int i = 1;
            while (true) {
                m[] mVarArr2 = this.x;
                if (i >= mVarArr2.length) {
                    break;
                }
                mVarArr2[i].a0(j, zA0);
                i++;
            }
            if (zA0) {
                this.k.b();
            }
        }
        return j;
    }

    public void u() {
        this.b.e(this);
        for (m mVar : this.w) {
            mVar.X();
        }
        this.t = null;
    }
}
