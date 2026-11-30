package androidx.media3.exoplayer;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class g2 extends l6.a {
    private final int h;
    private final int i;
    private final int[] j;
    private final int[] k;
    private final e6.d0[] l;
    private final Object[] m;
    private final HashMap<Object, Integer> n;

    class a extends b7.w {
        private final e6.d0.c f;

        a(e6.d0 d0Var) {
            super(d0Var);
            this.f = new e6.d0.c();
        }

        @Override // b7.w, e6.d0
        public e6.d0.b g(int i, e6.d0.b bVar, boolean z) {
            e6.d0.b bVarG = super.g(i, bVar, z);
            if (super.n(bVarG.c, this.f).f()) {
                bVarG.u(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, e6.b.g, true);
                return bVarG;
            }
            bVarG.f = true;
            return bVarG;
        }
    }

    public g2(Collection<? extends p1> collection, b7.d1 d1Var) {
        this(G(collection), H(collection), d1Var);
    }

    private static e6.d0[] G(Collection<? extends p1> collection) {
        e6.d0[] d0VarArr = new e6.d0[collection.size()];
        Iterator<? extends p1> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            d0VarArr[i] = it.next().getTimeline();
            i++;
        }
        return d0VarArr;
    }

    private static Object[] H(Collection<? extends p1> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends p1> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next().getUid();
            i++;
        }
        return objArr;
    }

    @Override // l6.a
    protected int A(int i) {
        return this.k[i];
    }

    @Override // l6.a
    protected e6.d0 D(int i) {
        return this.l[i];
    }

    public g2 E(b7.d1 d1Var) {
        e6.d0[] d0VarArr = new e6.d0[this.l.length];
        int i = 0;
        while (true) {
            e6.d0[] d0VarArr2 = this.l;
            if (i >= d0VarArr2.length) {
                return new g2(d0VarArr, this.m, d1Var);
            }
            d0VarArr[i] = new a(d0VarArr2[i]);
            i++;
        }
    }

    List<e6.d0> F() {
        return Arrays.asList(this.l);
    }

    @Override // e6.d0
    public int i() {
        return this.i;
    }

    @Override // e6.d0
    public int p() {
        return this.h;
    }

    @Override // l6.a
    protected int s(Object obj) {
        Integer num = this.n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // l6.a
    protected int t(int i) {
        return h6.q0.g(this.j, i + 1, false, false);
    }

    @Override // l6.a
    protected int u(int i) {
        return h6.q0.g(this.k, i + 1, false, false);
    }

    @Override // l6.a
    protected Object x(int i) {
        return this.m[i];
    }

    @Override // l6.a
    protected int z(int i) {
        return this.j[i];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private g2(e6.d0[] d0VarArr, Object[] objArr, b7.d1 d1Var) {
        super(false, d1Var);
        int i = 0;
        int length = d0VarArr.length;
        this.l = d0VarArr;
        this.j = new int[length];
        this.k = new int[length];
        this.m = objArr;
        this.n = new HashMap<>();
        int length2 = d0VarArr.length;
        int iP = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length2) {
            e6.d0 d0Var = d0VarArr[i];
            this.l[i3] = d0Var;
            this.k[i3] = iP;
            this.j[i3] = i2;
            iP += d0Var.p();
            i2 += this.l[i3].i();
            this.n.put(objArr[i3], Integer.valueOf(i3));
            i++;
            i3++;
        }
        this.h = iP;
        this.i = i2;
    }
}
