package cf0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class a<GVH extends RecyclerView.f0, CVH extends RecyclerView.f0> extends RecyclerView.h<RecyclerView.f0> implements bf0.a<GVH, CVH> {
    @Override // bf0.a
    public boolean A(int i, boolean z, Object obj) {
        return I(i, z);
    }

    @Override // bf0.a
    public boolean C(int i, boolean z, Object obj) {
        return J(i, z);
    }

    public boolean I(int i, boolean z) {
        return true;
    }

    public boolean J(int i, boolean z) {
        return true;
    }

    @Override // bf0.a
    public void d(GVH gvh, int i, int i2, List<Object> list) {
        c(gvh, i, i2);
    }

    @Override // bf0.a
    public void g(CVH cvh, int i, int i2, int i3, List<Object> list) {
        f(cvh, i, i2, i3);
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

    @Override // bf0.a
    public boolean l(int i) {
        return false;
    }

    @Override // bf0.a
    public int o(int i) {
        return 0;
    }

    public final void onBindViewHolder(RecyclerView.f0 f0Var, int i) {
    }

    public final RecyclerView.f0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        throw new IllegalStateException("This method should not be called");
    }

    @Override // bf0.a
    public int x(int i, int i2) {
        return 0;
    }
}
