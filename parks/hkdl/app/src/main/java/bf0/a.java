package bf0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.f0;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public interface a<GVH extends RecyclerView.f0, CVH extends RecyclerView.f0> {
    boolean A(int i, boolean z, Object obj);

    boolean C(int i, boolean z, Object obj);

    boolean D(GVH gvh, int i, int i2, int i3, boolean z);

    int a();

    int b(int i);

    void c(GVH gvh, int i, int i2);

    void d(GVH gvh, int i, int i2, List<Object> list);

    void f(CVH cvh, int i, int i2, int i3);

    void g(CVH cvh, int i, int i2, int i3, List<Object> list);

    GVH k(ViewGroup viewGroup, int i);

    boolean l(int i);

    int o(int i);

    long p(int i, int i2);

    CVH t(ViewGroup viewGroup, int i);

    long u(int i);

    int x(int i, int i2);
}
