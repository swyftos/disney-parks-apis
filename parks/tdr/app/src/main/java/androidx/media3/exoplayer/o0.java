package androidx.media3.exoplayer;

import K0.C0395b;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PlaylistTimeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class o0 extends R0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f10975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f10976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f10977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f10978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final K0.E[] f10979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object[] f10980m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final HashMap<Object, Integer> f10981n;

    /* JADX INFO: compiled from: PlaylistTimeline.java */
    class a extends androidx.media3.exoplayer.source.m {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final K0.E.c f10982f;

        a(K0.E e5) {
            super(e5);
            this.f10982f = new K0.E.c();
        }

        @Override // androidx.media3.exoplayer.source.m, K0.E
        public K0.E.b g(int i5, K0.E.b bVar, boolean z4) {
            K0.E.b bVarG = super.g(i5, bVar, z4);
            if (super.n(bVarG.f1572c, this.f10982f).f()) {
                bVarG.t(bVar.f1570a, bVar.f1571b, bVar.f1572c, bVar.f1573d, bVar.f1574e, C0395b.f1746g, true);
                return bVarG;
            }
            bVarG.f1575f = true;
            return bVarG;
        }
    }

    public o0(Collection<? extends Y> collection, Y0.r rVar) {
        this(G(collection), H(collection), rVar);
    }

    private static K0.E[] G(Collection<? extends Y> collection) {
        K0.E[] eArr = new K0.E[collection.size()];
        Iterator<? extends Y> it = collection.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            eArr[i5] = it.next().b();
            i5++;
        }
        return eArr;
    }

    private static Object[] H(Collection<? extends Y> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends Y> it = collection.iterator();
        int i5 = 0;
        while (it.hasNext()) {
            objArr[i5] = it.next().a();
            i5++;
        }
        return objArr;
    }

    @Override // R0.a
    protected int A(int i5) {
        return this.f10978k[i5];
    }

    @Override // R0.a
    protected K0.E D(int i5) {
        return this.f10979l[i5];
    }

    public o0 E(Y0.r rVar) {
        K0.E[] eArr = new K0.E[this.f10979l.length];
        int i5 = 0;
        while (true) {
            K0.E[] eArr2 = this.f10979l;
            if (i5 >= eArr2.length) {
                return new o0(eArr, this.f10980m, rVar);
            }
            eArr[i5] = new a(eArr2[i5]);
            i5++;
        }
    }

    List<K0.E> F() {
        return Arrays.asList(this.f10979l);
    }

    @Override // K0.E
    public int i() {
        return this.f10976i;
    }

    @Override // K0.E
    public int p() {
        return this.f10975h;
    }

    @Override // R0.a
    protected int s(Object obj) {
        Integer num = this.f10981n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // R0.a
    protected int t(int i5) {
        return N0.G.f(this.f10977j, i5 + 1, false, false);
    }

    @Override // R0.a
    protected int u(int i5) {
        return N0.G.f(this.f10978k, i5 + 1, false, false);
    }

    @Override // R0.a
    protected Object x(int i5) {
        return this.f10980m[i5];
    }

    @Override // R0.a
    protected int z(int i5) {
        return this.f10977j[i5];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private o0(K0.E[] eArr, Object[] objArr, Y0.r rVar) {
        super(false, rVar);
        int i5 = 0;
        int length = eArr.length;
        this.f10979l = eArr;
        this.f10977j = new int[length];
        this.f10978k = new int[length];
        this.f10980m = objArr;
        this.f10981n = new HashMap<>();
        int length2 = eArr.length;
        int iP = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < length2) {
            K0.E e5 = eArr[i5];
            this.f10979l[i7] = e5;
            this.f10978k[i7] = iP;
            this.f10977j[i7] = i6;
            iP += e5.p();
            i6 += this.f10979l[i7].i();
            this.f10981n.put(objArr[i7], Integer.valueOf(i7));
            i5++;
            i7++;
        }
        this.f10975h = iP;
        this.f10976i = i6;
    }
}
