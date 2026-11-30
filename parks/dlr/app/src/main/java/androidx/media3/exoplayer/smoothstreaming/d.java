package androidx.media3.exoplayer.smoothstreaming;

import androidx.media3.exoplayer.k1;
import b7.b1;
import b7.c0;
import b7.c1;
import b7.j;
import b7.l0;
import b7.l1;
import c7.i;
import com.google.common.base.s;
import com.google.common.base.z;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import e6.e0;
import e7.r;
import f7.e;
import f7.k;
import f7.n;
import j6.x;
import java.io.IOException;
import java.util.ArrayList;
import l6.d0;
import q6.t;
import q6.u;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class d implements c0, c1.a<i<b>> {
    private final b.a a;
    private final x b;
    private final n c;
    private final u d;
    private final t.a e;
    private final k f;
    private final l0.a g;
    private final f7.b h;
    private final l1 i;
    private final j j;
    private final z<g7.a> k;
    private c0.a l;
    private a7.a m;
    private i<b>[] n = k(0);
    private c1 o;

    public d(a7.a aVar, b.a aVar2, x xVar, j jVar, e eVar, u uVar, t.a aVar3, k kVar, l0.a aVar4, n nVar, f7.b bVar, z<g7.a> zVar) {
        this.m = aVar;
        this.a = aVar2;
        this.b = xVar;
        this.c = nVar;
        this.d = uVar;
        this.e = aVar3;
        this.f = kVar;
        this.g = aVar4;
        this.h = bVar;
        this.j = jVar;
        this.k = zVar;
        this.i = j(aVar, uVar, aVar2);
        this.o = jVar.empty();
    }

    private i<b> i(r rVar, long j) {
        int iD = this.i.d(rVar.getTrackGroup());
        b bVarC = this.a.c(this.c, this.m, iD, rVar, this.b, null);
        int i = this.m.f[iD].a;
        f7.b bVar = this.h;
        u uVar = this.d;
        t.a aVar = this.e;
        k kVar = this.f;
        l0.a aVar2 = this.g;
        z<g7.a> zVar = this.k;
        return new i<>(i, null, null, bVarC, this, bVar, j, uVar, aVar, kVar, aVar2, false, zVar != null ? (g7.a) zVar.get() : null);
    }

    private static l1 j(a7.a aVar, u uVar, b.a aVar2) {
        e0[] e0VarArr = new e0[aVar.f.length];
        int i = 0;
        while (true) {
            a7.a.b[] bVarArr = aVar.f;
            if (i >= bVarArr.length) {
                return new l1(e0VarArr);
            }
            androidx.media3.common.a[] aVarArr = bVarArr[i].j;
            androidx.media3.common.a[] aVarArr2 = new androidx.media3.common.a[aVarArr.length];
            for (int i2 = 0; i2 < aVarArr.length; i2++) {
                androidx.media3.common.a aVar3 = aVarArr[i2];
                aVarArr2[i2] = aVar2.d(aVar3.b().X(uVar.b(aVar3)).P());
            }
            e0VarArr[i] = new e0(Integer.toString(i), aVarArr2);
            i++;
        }
    }

    private static i<b>[] k(int i) {
        return new i[i];
    }

    @Override // b7.c0
    public long a(long j, d0 d0Var) {
        for (i<b> iVar : this.n) {
            if (iVar.a == 2) {
                return iVar.a(j, d0Var);
            }
        }
        return j;
    }

    @Override // b7.c0, b7.c1
    public boolean b(k1 k1Var) {
        return this.o.b(k1Var);
    }

    @Override // b7.c0
    public void c(c0.a aVar, long j) {
        this.l = aVar;
        aVar.f(this);
    }

    @Override // b7.c0
    public void discardBuffer(long j, boolean z) {
        for (i<b> iVar : this.n) {
            iVar.discardBuffer(j, z);
        }
    }

    @Override // b7.c0
    public long g(r[] rVarArr, boolean[] zArr, b1[] b1VarArr, boolean[] zArr2, long j) {
        r rVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < rVarArr.length; i++) {
            b1 b1Var = b1VarArr[i];
            if (b1Var != null) {
                i iVar = (i) b1Var;
                if (rVarArr[i] == null || !zArr[i]) {
                    iVar.G();
                    b1VarArr[i] = null;
                } else {
                    ((b) iVar.u()).b((r) s.s(rVarArr[i]));
                    arrayList.add(iVar);
                }
            }
            if (b1VarArr[i] == null && (rVar = rVarArr[i]) != null) {
                i<b> iVarI = i(rVar, j);
                arrayList.add(iVarI);
                b1VarArr[i] = iVarI;
                zArr2[i] = true;
            }
        }
        i<b>[] iVarArrK = k(arrayList.size());
        this.n = iVarArrK;
        arrayList.toArray(iVarArrK);
        this.o = this.j.a(arrayList, n1.o(arrayList, new com.google.common.base.k() { // from class: androidx.media3.exoplayer.smoothstreaming.c
            public final Object apply(Object obj) {
                return v0.z(Integer.valueOf(((i) obj).a));
            }
        }));
        return j;
    }

    @Override // b7.c0, b7.c1
    public long getBufferedPositionUs() {
        return this.o.getBufferedPositionUs();
    }

    @Override // b7.c0, b7.c1
    public long getNextLoadPositionUs() {
        return this.o.getNextLoadPositionUs();
    }

    @Override // b7.c0
    public l1 getTrackGroups() {
        return this.i;
    }

    @Override // b7.c0, b7.c1
    public boolean isLoading() {
        return this.o.isLoading();
    }

    @Override // b7.c1.a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public void d(i<b> iVar) {
        ((c0.a) s.s(this.l)).d(this);
    }

    public void m() {
        for (i<b> iVar : this.n) {
            iVar.G();
        }
        this.l = null;
    }

    @Override // b7.c0
    public void maybeThrowPrepareError() throws IOException {
        this.c.maybeThrowError();
    }

    public void n(a7.a aVar) {
        this.m = aVar;
        for (i<b> iVar : this.n) {
            ((b) iVar.u()).d(aVar);
        }
        ((c0.a) s.s(this.l)).d(this);
    }

    @Override // b7.c0
    public long readDiscontinuity() {
        return -9223372036854775807L;
    }

    @Override // b7.c0, b7.c1
    public void reevaluateBuffer(long j) {
        this.o.reevaluateBuffer(j);
    }

    @Override // b7.c0
    public long seekToUs(long j) throws Throwable {
        for (i<b> iVar : this.n) {
            iVar.J(j);
        }
        return j;
    }
}
