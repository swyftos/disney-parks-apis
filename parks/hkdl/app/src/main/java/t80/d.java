package t80;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.p;
import v80.b0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class d {
    public static c a(View view) {
        c cVarG = b0.g(view.getContext());
        p.e(cVarG instanceof c, "The Activity should implement RecyclerViewClickListener.");
        return cVarG;
    }

    public static c b(RecyclerView.f0 f0Var) {
        return a(f0Var.itemView);
    }
}
