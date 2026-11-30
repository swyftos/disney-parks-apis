package ie0;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class c {
    public static RecyclerView.g0 a(RecyclerView recyclerView, float f, float f2) {
        View viewFindChildViewUnder = recyclerView.findChildViewUnder(f, f2);
        if (viewFindChildViewUnder != null) {
            return recyclerView.getChildViewHolder(viewFindChildViewUnder);
        }
        return null;
    }

    public static int b(RecyclerView.g0 g0Var) {
        int layoutPosition = g0Var.getLayoutPosition();
        if (layoutPosition == g0Var.getAdapterPosition()) {
            return layoutPosition;
        }
        return -1;
    }
}
