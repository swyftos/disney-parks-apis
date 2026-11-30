package ie0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class a<GVH extends RecyclerView.g0, CVH extends RecyclerView.g0> extends RecyclerView.h<RecyclerView.g0> implements he0.a<GVH, CVH> {
    @Override // he0.a
    public boolean A(int i, boolean z, Object obj) {
        return I(i, z);
    }

    @Override // he0.a
    public boolean C(int i, boolean z, Object obj) {
        return J(i, z);
    }

    public boolean I(int i, boolean z) {
        return true;
    }

    public boolean J(int i, boolean z) {
        return true;
    }

    @Override // he0.a
    public void e(GVH gvh, int i, int i2, List<Object> list) {
        d(gvh, i, i2);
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

    @Override // he0.a
    public void j(CVH cvh, int i, int i2, int i3, List<Object> list) {
        h(cvh, i, i2, i3);
    }

    @Override // he0.a
    public boolean o(int i) {
        return false;
    }

    public final void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
    }

    public final RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // he0.a
    public int r(int i) {
        return 0;
    }

    @Override // he0.a
    public int y(int i, int i2) {
        return 0;
    }
}
