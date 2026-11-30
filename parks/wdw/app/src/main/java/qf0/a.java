package qf0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import java.util.List;

/* JADX INFO: loaded from: classes36.dex */
public abstract class a<GVH extends RecyclerView.g0, CVH extends RecyclerView.g0> extends RecyclerView.h<RecyclerView.g0> implements pf0.a<GVH, CVH> {
    @Override // pf0.a
    public int D(int i) {
        return 0;
    }

    @Override // pf0.a
    public int N(int i, int i2) {
        return 0;
    }

    @Override // pf0.a
    public boolean P(int i, boolean z, Object obj) {
        return b0(i, z);
    }

    @Override // pf0.a
    public boolean R(int i, boolean z, Object obj) {
        return c0(i, z);
    }

    public boolean b0(int i, boolean z) {
        return true;
    }

    public boolean c0(int i, boolean z) {
        return true;
    }

    public final int getItemCount() {
        return 0;
    }

    public final long getItemId(int i) {
        return -1L;
    }

    public final int getItemViewType(int i) {
        return 0;
    }

    @Override // pf0.a
    public void m(GVH gvh, int i, int i2, List<Object> list) {
        k(gvh, i, i2);
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // pf0.a
    public void s(CVH cvh, int i, int i2, int i3, List<Object> list) {
        q(cvh, i, i2, i3);
    }

    @Override // pf0.a
    public boolean x(int i) {
        return false;
    }
}
