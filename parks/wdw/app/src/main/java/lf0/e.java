package lf0;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes36.dex */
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

    @Override // lf0.b.a
    public final void G(RecyclerView.h hVar, Object obj, int i, int i2) {
        h0(i, i2);
    }

    @Override // lf0.b.a
    public final void J(RecyclerView.h hVar, Object obj, int i, int i2, Object obj2) {
        f0(i, i2, obj2);
    }

    @Override // lf0.b.a
    public final void L(RecyclerView.h hVar, Object obj) {
        d0();
    }

    @Override // lf0.b.a
    public final void O(RecyclerView.h hVar, Object obj, int i, int i2, int i3) {
        i0(i, i2, i3);
    }

    public void Q(VH vh, int i) {
        if (c0()) {
            qf0.d.d(this.a, vh, i);
        }
    }

    @Override // lf0.b.a
    public final void W(RecyclerView.h hVar, Object obj, int i, int i2) {
        g0(i, i2);
    }

    @Override // lf0.g
    public void X(VH vh, int i) {
        if (c0()) {
            qf0.d.b(this.a, vh, i);
        }
    }

    public RecyclerView.h<VH> b0() {
        return this.a;
    }

    public boolean c0() {
        return this.a != null;
    }

    protected void d0() {
        notifyDataSetChanged();
    }

    protected void e0(int i, int i2) {
        notifyItemRangeChanged(i, i2);
    }

    protected void f0(int i, int i2, Object obj) {
        notifyItemRangeChanged(i, i2, obj);
    }

    protected void g0(int i, int i2) {
        notifyItemRangeInserted(i, i2);
    }

    protected void h0(int i, int i2) {
        notifyItemRangeRemoved(i, i2);
    }

    protected void i0(int i, int i2, int i3) {
        if (i3 == 1) {
            notifyItemMoved(i, i2);
            return;
        }
        throw new IllegalStateException("itemCount should be always 1  (actual: " + i3 + ")");
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (c0()) {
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
        if (c0()) {
            this.a.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public boolean onFailedToRecycleView(VH vh) {
        return u(vh, vh.getItemViewType());
    }

    public void onViewAttachedToWindow(VH vh) {
        X(vh, vh.getItemViewType());
    }

    public void onViewDetachedFromWindow(VH vh) {
        z(vh, vh.getItemViewType());
    }

    public void onViewRecycled(VH vh) {
        Q(vh, vh.getItemViewType());
    }

    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        if (c0()) {
            this.a.setHasStableIds(z);
        }
    }

    @Override // lf0.b.a
    public final void t(RecyclerView.h hVar, Object obj, int i, int i2) {
        e0(i, i2);
    }

    @Override // lf0.g
    public boolean u(VH vh, int i) {
        if (c0() ? qf0.d.a(this.a, vh, i) : false) {
            return true;
        }
        return super.onFailedToRecycleView(vh);
    }

    @Override // lf0.h
    public void y(f fVar, int i) {
        fVar.a = b0();
        fVar.c = i;
    }

    @Override // lf0.g
    public void z(VH vh, int i) {
        if (c0()) {
            qf0.d.c(this.a, vh, i);
        }
    }
}
