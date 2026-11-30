package com.h6ah4i.android.widget.advrecyclerview.expandable;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import de0.e;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
class c extends e<RecyclerView.g0> {
    private he0.a d;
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
        he0.a aVarU = U(hVar);
        this.d = aVarU;
        if (aVarU == null) {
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

    private void R(RecyclerView.g0 g0Var, int i, int i2) {
        if (g0Var instanceof ge0.a) {
            ge0.a aVar = (ge0.a) g0Var;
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

    private static he0.a U(RecyclerView.h hVar) {
        return (he0.a) ie0.e.a(hVar, he0.a.class);
    }

    private void Z() {
        b bVar = this.f;
        if (bVar != null) {
            long[] jArrJ = bVar.j();
            this.f.b(this.d, 0, this.e.h());
            this.f.s(jArrJ, null, null, null);
        }
    }

    private static void a0(RecyclerView.g0 g0Var, int i) {
        if (g0Var instanceof he0.c) {
            he0.c cVar = (he0.c) g0Var;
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

    @Override // de0.e, de0.g
    public void B(RecyclerView.g0 g0Var, int i) {
        if (g0Var instanceof he0.c) {
            ((he0.c) g0Var).a(-1);
        }
        super.B(g0Var, i);
    }

    @Override // de0.e
    protected void K() {
        Z();
        super.K();
    }

    @Override // de0.e
    protected void L(int i, int i2) {
        super.L(i, i2);
    }

    @Override // de0.e
    protected void N(int i, int i2) {
        Z();
        super.N(i, i2);
    }

    @Override // de0.e
    protected void O(int i, int i2) {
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
            Z();
        }
        super.O(i, i2);
    }

    @Override // de0.e
    protected void P(int i, int i2, int i3) {
        Z();
        super.P(i, i2, i3);
    }

    boolean Q(int i, boolean z, Object obj) {
        if (!this.f.n(i) || !this.d.A(i, z, obj)) {
            return false;
        }
        if (this.f.c(i)) {
            notifyItemRangeRemoved(this.f.h(a.c(i)) + 1, this.f.f(i));
        }
        notifyItemChanged(this.f.h(a.c(i)), obj);
        return true;
    }

    void S() {
        if (this.f.m() || this.f.l()) {
            return;
        }
        this.f.b(this.d, 1, this.e.h());
        notifyDataSetChanged();
    }

    boolean T(int i, boolean z, Object obj) {
        if (this.f.n(i) || !this.d.C(i, z, obj)) {
            return false;
        }
        if (this.f.e(i)) {
            notifyItemRangeInserted(this.f.h(a.c(i)) + 1, this.f.f(i));
        }
        notifyItemChanged(this.f.h(a.c(i)), obj);
        return true;
    }

    long V(int i) {
        return this.f.g(i);
    }

    boolean W() {
        return this.f.k();
    }

    boolean X(int i) {
        return this.f.n(i);
    }

    boolean Y(RecyclerView.g0 g0Var, int i, int i2, int i3) {
        if (this.d == null) {
            return false;
        }
        long jG = this.f.g(i);
        int iD = a.d(jG);
        if (a.a(jG) != -1) {
            return false;
        }
        boolean zN = this.f.n(iD);
        if (!this.d.D(g0Var, iD, i2, i3, !zN)) {
            return false;
        }
        if (zN) {
            Q(iD, true, null);
        } else {
            T(iD, true, null);
        }
        return true;
    }

    void b0(RecyclerViewExpandableItemManager.b bVar) {
    }

    void c0(RecyclerViewExpandableItemManager.c cVar) {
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
        return iA == -1 ? de0.c.b(this.d.getGroupId(iD)) : de0.c.a(this.d.getGroupId(iD), this.d.getChildId(iD, iA));
    }

    public int getItemViewType(int i) {
        if (this.d == null) {
            return 0;
        }
        long jG = this.f.g(i);
        int iD = a.d(jG);
        int iA = a.a(jG);
        int iR = iA == -1 ? this.d.r(iD) : this.d.y(iD, iA);
        if ((iR & Integer.MIN_VALUE) == 0) {
            return iA == -1 ? iR | Integer.MIN_VALUE : iR;
        }
        throw new IllegalStateException("Illegal view type (type = " + Integer.toHexString(iR) + ")");
    }

    @Override // de0.e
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
        a0(g0Var, i2);
        R(g0Var, iD, iA);
        if (iA == -1) {
            this.d.e(g0Var, iD, itemViewType, list);
        } else {
            this.d.j(g0Var, iD, iA, itemViewType, list);
        }
    }

    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        he0.a aVar = this.d;
        if (aVar == null) {
            throw new IllegalStateException();
        }
        int i2 = Integer.MAX_VALUE & i;
        RecyclerView.g0 g0VarN = (i & Integer.MIN_VALUE) != 0 ? aVar.n(viewGroup, i2) : aVar.w(viewGroup, i2);
        if (g0VarN instanceof he0.c) {
            ((he0.c) g0VarN).a(-1);
        }
        return g0VarN;
    }
}
