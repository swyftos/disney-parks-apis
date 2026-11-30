package pf0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import java.util.List;

/* JADX INFO: loaded from: classes36.dex */
public interface a<GVH extends RecyclerView.g0, CVH extends RecyclerView.g0> {
    int D(int i);

    CVH K(ViewGroup viewGroup, int i);

    int N(int i, int i2);

    boolean P(int i, boolean z, Object obj);

    boolean R(int i, boolean z, Object obj);

    boolean S(GVH gvh, int i, int i2, int i3, boolean z);

    int c(int i);

    long getChildId(int i, int i2);

    int getGroupCount();

    long getGroupId(int i);

    void k(GVH gvh, int i, int i2);

    void m(GVH gvh, int i, int i2, List<Object> list);

    void q(CVH cvh, int i, int i2, int i3);

    void s(CVH cvh, int i, int i2, int i3, List<Object> list);

    GVH w(ViewGroup viewGroup, int i);

    boolean x(int i);
}
