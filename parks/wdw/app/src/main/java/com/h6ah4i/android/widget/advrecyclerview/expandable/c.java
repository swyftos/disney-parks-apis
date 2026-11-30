package com.h6ah4i.android.widget.advrecyclerview.expandable;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import lf0.e;

/* JADX INFO: loaded from: classes36.dex */
class c extends e<RecyclerView.g0> {
    private pf0.a d;
    private RecyclerViewExpandableItemManager e;
    private b f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;

    public c(RecyclerViewExpandableItemManager recyclerViewExpandableItemManager, RecyclerView.h<RecyclerView.g0> hVar, long[] jArr) {
        super(hVar);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        pf0.a aVarN0 = n0(hVar);
        this.d = aVarN0;
        if (aVarN0 == null) {
            throw new IllegalArgumentException("adapter does not implement ExpandableItemAdapter");
        }
        if (recyclerViewExpandableItemManager == null) {
            throw new IllegalArgumentException("manager cannot be null");
        }
        this.e = recyclerViewExpandableItemManager;
        b bVar = new b();
        this.f = bVar;
        bVar.b(this.d, 0, this.e.h());
        if (jArr != null) {
            this.f.s(jArr, null, null, null);
        }
    }

    private void k0(RecyclerView.g0 g0Var, int i, int i2) {
        if (g0Var instanceof of0.a) {
            of0.a aVar = (of0.a) g0Var;
            int i3 = this.g;
            boolean z = false;
            boolean z2 = (i3 == -1 || this.h == -1) ? false : true;
            int i4 = this.i;
            boolean z3 = (i4 == -1 || this.j == -1) ? false : true;
            boolean z4 = i >= i3 && i <= this.h;
            if (i != -1 && i2 >= i4 && i2 <= this.j) {
                z = true;
            }
            int iB = aVar.b();
            if ((iB & 1) == 0 || (iB & 4) != 0) {
                return;
            }
            if (!z2 || z4) {
                if (!z3 || (z3 && z)) {
                    aVar.a(iB | (-2147483644));
                }
            }
        }
    }

    private static pf0.a n0(RecyclerView.h hVar) {
        return (pf0.a) qf0.e.a(hVar, pf0.a.class);
    }

    private void s0() {
        b bVar = this.f;
        if (bVar != null) {
            long[] jArrJ = bVar.j();
            this.f.b(this.d, 0, this.e.h());
            this.f.s(jArrJ, null, null, null);
        }
    }

    private static void t0(RecyclerView.g0 g0Var, int i) {
        if (g0Var instanceof pf0.c) {
            pf0.c cVar = (pf0.c) g0Var;
            int iB = cVar.b();
            if (iB != -1 && ((iB ^ i) & 4) != 0) {
                i |= 8;
            }
            if (iB == -1 || ((iB ^ i) & Integer.MAX_VALUE) != 0) {
                i |= Integer.MIN_VALUE;
            }
            cVar.a(i);
        }
    }

    @Override // lf0.e, lf0.g
    public void Q(RecyclerView.g0 g0Var, int i) {
        if (g0Var instanceof pf0.c) {
            ((pf0.c) g0Var).a(-1);
        }
        super.Q(g0Var, i);
    }

    @Override // lf0.e
    protected void d0() {
        s0();
        super.d0();
    }

    @Override // lf0.e
    protected void e0(int i, int i2) {
        super.e0(i, i2);
    }

    @Override // lf0.e
    protected void g0(int i, int i2) {
        s0();
        super.g0(i, i2);
    }

    public int getItemCount() {
        return this.f.i();
    }

    public long getItemId(int i) {
        if (this.d == null) {
            return -1L;
        }
        long jG = this.f.g(i);
        int iD = a.d(jG);
        int iA = a.a(jG);
        return iA == -1 ? lf0.c.b(this.d.getGroupId(iD)) : lf0.c.a(this.d.getGroupId(iD), this.d.getChildId(iD, iA));
    }

    public int getItemViewType(int i) {
        if (this.d == null) {
            return 0;
        }
        long jG = this.f.g(i);
        int iD = a.d(jG);
        int iA = a.a(jG);
        int iD2 = iA == -1 ? this.d.D(iD) : this.d.N(iD, iA);
        if ((iD2 & Integer.MIN_VALUE) == 0) {
            return iA == -1 ? iD2 | Integer.MIN_VALUE : iD2;
        }
        throw new IllegalStateException("Illegal view type (type = " + Integer.toHexString(iD2) + ")");
    }

    @Override // lf0.e
    protected void h0(int i, int i2) {
        if (i2 == 1) {
            long jG = this.f.g(i);
            int iD = a.d(jG);
            int iA = a.a(jG);
            if (iA == -1) {
                this.f.q(iD);
            } else {
                this.f.o(iD, iA);
            }
        } else {
            s0();
        }
        super.h0(i, i2);
    }

    @Override // lf0.e
    protected void i0(int i, int i2, int i3) {
        s0();
        super.i0(i, i2, i3);
    }

    boolean j0(int i, boolean z, Object obj) {
        if (!this.f.n(i) || !this.d.P(i, z, obj)) {
            return false;
        }
        if (this.f.c(i)) {
            notifyItemRangeRemoved(this.f.h(a.c(i)) + 1, this.f.f(i));
        }
        notifyItemChanged(this.f.h(a.c(i)), obj);
        return true;
    }

    void l0() {
        if (this.f.m() || this.f.l()) {
            return;
        }
        this.f.b(this.d, 1, this.e.h());
        notifyDataSetChanged();
    }

    boolean m0(int i, boolean z, Object obj) {
        if (this.f.n(i) || !this.d.R(i, z, obj)) {
            return false;
        }
        if (this.f.e(i)) {
            notifyItemRangeInserted(this.f.h(a.c(i)) + 1, this.f.f(i));
        }
        notifyItemChanged(this.f.h(a.c(i)), obj);
        return true;
    }

    long o0(int i) {
        return this.f.g(i);
    }

    @Override // lf0.e
    public void onBindViewHolder(RecyclerView.g0 g0Var, int i, List<Object> list) {
        if (this.d == null) {
            return;
        }
        long jG = this.f.g(i);
        int iD = a.d(jG);
        int iA = a.a(jG);
        int itemViewType = g0Var.getItemViewType() & Integer.MAX_VALUE;
        int i2 = iA == -1 ? 1 : 2;
        if (this.f.n(iD)) {
            i2 |= 4;
        }
        t0(g0Var, i2);
        k0(g0Var, iD, iA);
        if (iA == -1) {
            this.d.m(g0Var, iD, itemViewType, list);
        } else {
            this.d.s(g0Var, iD, iA, itemViewType, list);
        }
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        pf0.a aVar = this.d;
        if (aVar == null) {
            throw new IllegalStateException();
        }
        int i2 = Integer.MAX_VALUE & i;
        RecyclerView.g0 g0VarW = (i & Integer.MIN_VALUE) != 0 ? aVar.w(viewGroup, i2) : aVar.K(viewGroup, i2);
        if (g0VarW instanceof pf0.c) {
            ((pf0.c) g0VarW).a(-1);
        }
        return g0VarW;
    }

    boolean p0() {
        return this.f.k();
    }

    boolean q0(int i) {
        return this.f.n(i);
    }

    boolean r0(RecyclerView.g0 g0Var, int i, int i2, int i3) {
        if (this.d == null) {
            return false;
        }
        long jG = this.f.g(i);
        int iD = a.d(jG);
        if (a.a(jG) != -1) {
            return false;
        }
        boolean zN = this.f.n(iD);
        if (!this.d.S(g0Var, iD, i2, i3, !zN)) {
            return false;
        }
        if (zN) {
            j0(iD, true, null);
        } else {
            m0(iD, true, null);
        }
        return true;
    }

    void u0(RecyclerViewExpandableItemManager.b bVar) {
    }

    void v0(RecyclerViewExpandableItemManager.c cVar) {
    }
}
