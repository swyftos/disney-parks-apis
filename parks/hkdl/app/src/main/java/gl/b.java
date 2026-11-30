package gl;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class b implements s9.a {
    private final LinearLayout a;
    public final RecyclerView b;

    private b(LinearLayout linearLayout, RecyclerView recyclerView) {
        this.a = linearLayout;
        this.b = recyclerView;
    }

    public static b a(View view) {
        int i = zk.c.d0;
        RecyclerView recyclerViewA = s9.b.a(view, i);
        if (recyclerViewA != null) {
            return new b((LinearLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
