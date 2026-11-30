package de0;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class e<VH extends RecyclerView.g0> extends RecyclerView.h<VH> implements h<VH>, b.a {
    protected static final List<Object> c = Collections.EMPTY_LIST;
    private RecyclerView.h<VH> a;
    private b b;

    public e(RecyclerView.h<VH> hVar) {
        this.a = hVar;
        b bVar = new b(this, hVar, null);
        this.b = bVar;
        this.a.registerAdapterDataObserver(bVar);
        super.setHasStableIds(this.a.hasStableIds());
    }

    public void B(VH vh, int i) {
        if (J()) {
            ie0.d.d(this.a, vh, i);
        }
    }

    @Override // de0.b.a
    public final void F(RecyclerView.h hVar, Object obj, int i, int i2) {
        N(i, i2);
    }

    @Override // de0.g
    public void G(VH vh, int i) {
        if (J()) {
            ie0.d.b(this.a, vh, i);
        }
    }

    @Override // de0.h
    public void H(f fVar, int i) {
        fVar.a = I();
        fVar.c = i;
    }

    public RecyclerView.h<VH> I() {
        return this.a;
    }

    public boolean J() {
        return this.a != null;
    }

    protected void K() {
        notifyDataSetChanged();
    }

    protected void L(int i, int i2) {
        notifyItemRangeChanged(i, i2);
    }

    protected void M(int i, int i2, Object obj) {
        notifyItemRangeChanged(i, i2, obj);
    }

    protected void N(int i, int i2) {
        notifyItemRangeInserted(i, i2);
    }

    protected void O(int i, int i2) {
        notifyItemRangeRemoved(i, i2);
    }

    protected void P(int i, int i2, int i3) {
        if (i3 == 1) {
            notifyItemMoved(i, i2);
            return;
        }
        throw new IllegalStateException("itemCount should be always 1  (actual: " + i3 + ")");
    }

    @Override // de0.b.a
    public final void k(RecyclerView.h hVar, Object obj, int i, int i2) {
        L(i, i2);
    }

    @Override // de0.g
    public boolean l(VH vh, int i) {
        if (J() ? ie0.d.a(this.a, vh, i) : false) {
            return true;
        }
        return super.onFailedToRecycleView(vh);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (J()) {
            this.a.onAttachedToRecyclerView(recyclerView);
        }
    }

    public void onBindViewHolder(VH vh, int i) {
        onBindViewHolder(vh, i, c);
    }

    public void onBindViewHolder(VH vh, int i, List<Object> list) {
        throw null;
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        if (J()) {
            this.a.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public boolean onFailedToRecycleView(VH vh) {
        return l(vh, vh.getItemViewType());
    }

    public void onViewAttachedToWindow(VH vh) {
        G(vh, vh.getItemViewType());
    }

    public void onViewDetachedFromWindow(VH vh) {
        p(vh, vh.getItemViewType());
    }

    public void onViewRecycled(VH vh) {
        B(vh, vh.getItemViewType());
    }

    @Override // de0.g
    public void p(VH vh, int i) {
        if (J()) {
            ie0.d.c(this.a, vh, i);
        }
    }

    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        if (J()) {
            this.a.setHasStableIds(z);
        }
    }

    @Override // de0.b.a
    public final void t(RecyclerView.h hVar, Object obj, int i, int i2) {
        O(i, i2);
    }

    @Override // de0.b.a
    public final void v(RecyclerView.h hVar, Object obj, int i, int i2, Object obj2) {
        M(i, i2, obj2);
    }

    @Override // de0.b.a
    public final void x(RecyclerView.h hVar, Object obj) {
        K();
    }

    @Override // de0.b.a
    public final void z(RecyclerView.h hVar, Object obj, int i, int i2, int i3) {
        P(i, i2, i3);
    }
}
