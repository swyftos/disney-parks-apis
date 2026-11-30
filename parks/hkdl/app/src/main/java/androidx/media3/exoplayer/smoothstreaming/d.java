package androidx.media3.exoplayer.smoothstreaming;

import a7.i;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.k1;
import androidx.media3.exoplayer.trackselection.r;
import androidx.media3.exoplayer.upstream.e;
import androidx.media3.exoplayer.upstream.k;
import androidx.media3.exoplayer.upstream.n;
import c6.d0;
import com.google.common.base.h;
import com.google.common.base.p;
import com.google.common.base.w;
import com.google.common.collect.j0;
import com.google.common.collect.u0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import l6.t;
import l6.u;
import x5.e0;
import z6.b1;
import z6.c0;
import z6.c1;
import z6.j;
import z6.l0;
import z6.l1;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d implements c0, c1.a<i<b>> {
    private final b.a a;
    private final d0 b;
    private final n c;
    private final u d;
    private final t.a e;
    private final k f;
    private final l0.a g;
    private final androidx.media3.exoplayer.upstream.b h;
    private final l1 i;
    private final j j;
    private final w<androidx.media3.exoplayer.util.b> k;
    private c0.a l;
    private x6.a m;
    private i<b>[] n = r(0);
    private c1 o;

    public d(x6.a aVar, b.a aVar2, d0 d0Var, j jVar, e eVar, u uVar, t.a aVar3, k kVar, l0.a aVar4, n nVar, androidx.media3.exoplayer.upstream.b bVar, w<androidx.media3.exoplayer.util.b> wVar) {
        this.m = aVar;
        this.a = aVar2;
        this.b = d0Var;
        this.c = nVar;
        this.d = uVar;
        this.e = aVar3;
        this.f = kVar;
        this.g = aVar4;
        this.h = bVar;
        this.j = jVar;
        this.k = wVar;
        this.i = p(aVar, uVar, aVar2);
        this.o = jVar.empty();
    }

    private i<b> o(r rVar, long j) {
        int iD = this.i.d(rVar.getTrackGroup());
        b bVarC = this.a.c(this.c, this.m, iD, rVar, this.b, null);
        int i = this.m.f[iD].a;
        androidx.media3.exoplayer.upstream.b bVar = this.h;
        u uVar = this.d;
        t.a aVar = this.e;
        k kVar = this.f;
        l0.a aVar2 = this.g;
        w<androidx.media3.exoplayer.util.b> wVar = this.k;
        return new i<>(i, null, null, bVarC, this, bVar, j, uVar, aVar, kVar, aVar2, false, wVar != null ? (androidx.media3.exoplayer.util.b) wVar.get() : null);
    }

    private static l1 p(x6.a aVar, u uVar, b.a aVar2) {
        e0[] e0VarArr = new e0[aVar.f.length];
        int i = 0;
        while (true) {
            x6.a.b[] bVarArr = aVar.f;
            if (i >= bVarArr.length) {
                return new l1(e0VarArr);
            }
            androidx.media3.common.a[] aVarArr = bVarArr[i].j;
            androidx.media3.common.a[] aVarArr2 = new androidx.media3.common.a[aVarArr.length];
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                androidx.media3.common.a aVar3 = aVarArr[i2];
                aVarArr2[i2] = aVar2.d(aVar3.b().X(uVar.i(aVar3)).P());
            }
            e0VarArr[i] = new e0(Integer.toString(i), aVarArr2);
            i++;
        }
    }

    private static i<b>[] r(int i) {
        return new i[i];
    }

    @Override // z6.c0, z6.c1
    public boolean b() {
        return this.o.b();
    }

    @Override // z6.c0
    public long c(long j, f6.l0 l0Var) {
        for (i<b> iVar : this.n) {
            if (iVar.a == 2) {
                return iVar.c(j, l0Var);
            }
        }
        return j;
    }

    @Override // z6.c0, z6.c1
    public long e() {
        return this.o.e();
    }

    @Override // z6.c0, z6.c1
    public void f(long j) {
        this.o.f(j);
    }

    @Override // z6.c0, z6.c1
    public boolean g(k1 k1Var) {
        return this.o.g(k1Var);
    }

    @Override // z6.c0, z6.c1
    public long h() {
        return this.o.h();
    }

    @Override // z6.c0
    public List<StreamKey> j(List<r> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            r rVar = list.get(i);
            int iD = this.i.d(rVar.getTrackGroup());
            for (int i2 = 0; i2 < rVar.length(); i2++) {
                arrayList.add(new StreamKey(iD, rVar.getIndexInTrackGroup(i2)));
            }
        }
        return arrayList;
    }

    @Override // z6.c0
    public long l(long j) throws Throwable {
        for (i<b> iVar : this.n) {
            iVar.W(j);
        }
        return j;
    }

    @Override // z6.c0
    public long m() {
        return -9223372036854775807L;
    }

    @Override // z6.c0
    public l1 q() {
        return this.i;
    }

    @Override // z6.c0
    public void s(c0.a aVar, long j) {
        this.l = aVar;
        aVar.i(this);
    }

    @Override // z6.c1.a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void k(i<b> iVar) {
        ((c0.a) p.s(this.l)).k(this);
    }

    @Override // z6.c0
    public void u() throws IOException {
        this.c.a();
    }

    public void v() {
        for (i<b> iVar : this.n) {
            iVar.T();
        }
        this.l = null;
    }

    @Override // z6.c0
    public long w(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        r rVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            if (b1Var != null) {
                i iVar = (i) b1Var;
                if (rVarArr[i] == null || !zArr[i]) {
                    iVar.T();
                    b1VarArr[i] = null;
                } else {
                    ((b) iVar.H()).b((r) p.s(rVarArr[i]));
                    arrayList.add(iVar);
                }
            }
            if (b1VarArr[i] == null && (rVar = rVarArr[i]) != null) {
                i<b> iVarO = o(rVar, j);
                arrayList.add(iVarO);
                b1VarArr[i] = iVarO;
                zArr2[i] = true;
            }
        }
        i<b>[] iVarArrR = r(arrayList.size());
        this.n = iVarArrR;
        arrayList.toArray(iVarArrR);
        this.o = this.j.a(arrayList, u0.n(arrayList, new h() { // from class: androidx.media3.exoplayer.smoothstreaming.c
            public final Object apply(Object obj) {
                return j0.x(Integer.valueOf(((i) obj).a));
            }
        }));
        return j;
    }

    @Override // z6.c0
    public void x(long j, boolean z) {
        for (i<b> iVar : this.n) {
            iVar.x(j, z);
        }
    }

    public void y(x6.a aVar) {
        this.m = aVar;
        for (i<b> iVar : this.n) {
            ((b) iVar.H()).d(aVar);
        }
        ((c0.a) p.s(this.l)).k(this);
    }
}
