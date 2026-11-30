package cf0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c {
    public static RecyclerView.f0 a(RecyclerView recyclerView, float f, float f2) {
        View viewI0 = recyclerView.i0(f, f2);
        if (viewI0 != null) {
            return recyclerView.z0(viewI0);
        }
        return null;
    }

    public static int b(RecyclerView.f0 f0Var) {
        int layoutPosition = f0Var.getLayoutPosition();
        if (layoutPosition == f0Var.getAdapterPosition()) {
            return layoutPosition;
        }
        return -1;
    }
}
