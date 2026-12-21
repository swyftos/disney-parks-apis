package androidx.media3.exoplayer;

import J0.C0883b;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PlaylistTimeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class o0 extends Q0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f20327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f20329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f20330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final J0.E[] f20331l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f20332m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap<Object, Integer> f20333n;

    /* JADX INFO: compiled from: PlaylistTimeline.java */
    class a extends androidx.media3.exoplayer.source.m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final J0.E.c f20334f;

        a(J0.E e10) {
            super(e10);
            this.f20334f = new J0.E.c();
        }

        @Override // androidx.media3.exoplayer.source.m, J0.E
        public J0.E.b g(int i10, J0.E.b bVar, boolean z10) {
            J0.E.b bVarG = super.g(i10, bVar, z10);
            if (super.n(bVarG.f3127c, this.f20334f).f()) {
                bVarG.t(bVar.f3125a, bVar.f3126b, bVar.f3127c, bVar.f3128d, bVar.f3129e, C0883b.f3301g, true);
                return bVarG;
            }
            bVarG.f3130f = true;
            return bVarG;
        }
    }

    public o0(Collection<? extends Y> collection, X0.r rVar) {
        this(G(collection), H(collection), rVar);
    }

    private static J0.E[] G(Collection<? extends Y> collection) {
        J0.E[] eArr = new J0.E[collection.size()];
        Iterator<? extends Y> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            eArr[i10] = it.next().b();
            i10++;
        }
        return eArr;
    }

    private static Object[] H(Collection<? extends Y> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends Y> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = it.next().a();
            i10++;
        }
        return objArr;
    }

    @Override // Q0.a
    protected int A(int i10) {
        return this.f20330k[i10];
    }

    @Override // Q0.a
    protected J0.E D(int i10) {
        return this.f20331l[i10];
    }

    public o0 E(X0.r rVar) {
        J0.E[] eArr = new J0.E[this.f20331l.length];
        int i10 = 0;
        while (true) {
            J0.E[] eArr2 = this.f20331l;
            if (i10 >= eArr2.length) {
                return new o0(eArr, this.f20332m, rVar);
            }
            eArr[i10] = new a(eArr2[i10]);
            i10++;
        }
    }

    List<J0.E> F() {
        return Arrays.asList(this.f20331l);
    }

    @Override // J0.E
    public int i() {
        return this.f20328i;
    }

    @Override // J0.E
    public int p() {
        return this.f20327h;
    }

    @Override // Q0.a
    protected int s(Object obj) {
        Integer num = this.f20333n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // Q0.a
    protected int t(int i10) {
        return M0.G.f(this.f20329j, i10 + 1, false, false);
    }

    @Override // Q0.a
    protected int u(int i10) {
        return M0.G.f(this.f20330k, i10 + 1, false, false);
    }

    @Override // Q0.a
    protected Object x(int i10) {
        return this.f20332m[i10];
    }

    @Override // Q0.a
    protected int z(int i10) {
        return this.f20329j[i10];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o0(J0.E[] eArr, Object[] objArr, X0.r rVar) {
        super(false, rVar);
        int i10 = 0;
        int length = eArr.length;
        this.f20331l = eArr;
        this.f20329j = new int[length];
        this.f20330k = new int[length];
        this.f20332m = objArr;
        this.f20333n = new HashMap<>();
        int length2 = eArr.length;
        int iP = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length2) {
            J0.E e10 = eArr[i10];
            this.f20331l[i12] = e10;
            this.f20330k[i12] = iP;
            this.f20329j[i12] = i11;
            iP += e10.p();
            i11 += this.f20331l[i12].i();
            this.f20333n.put(objArr[i12], Integer.valueOf(i12));
            i10++;
            i12++;
        }
        this.f20327h = iP;
        this.f20328i = i11;
    }
}
