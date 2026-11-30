package he0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface a<GVH extends RecyclerView.g0, CVH extends RecyclerView.g0> {
    boolean A(int i, boolean z, Object obj);

    boolean C(int i, boolean z, Object obj);

    boolean D(GVH gvh, int i, int i2, int i3, boolean z);

    int b(int i);

    void d(GVH gvh, int i, int i2);

    void e(GVH gvh, int i, int i2, List<Object> list);

    long getChildId(int i, int i2);

    int getGroupCount();

    long getGroupId(int i);

    void h(CVH cvh, int i, int i2, int i3);

    void j(CVH cvh, int i, int i2, int i3, List<Object> list);

    GVH n(ViewGroup viewGroup, int i);

    boolean o(int i);

    int r(int i);

    CVH w(ViewGroup viewGroup, int i);

    int y(int i, int i2);
}
