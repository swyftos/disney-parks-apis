package p073x7;

import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityFutureMultiAssignBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class E extends ViewDataBinding {
    public final OlcToolbar A;
    public final Button w;
    public final ConstraintLayout x;
    public final RecyclerView y;
    public final SwipeRefreshLayout z;

    protected E(Object obj, View view, int i, Button button, ConstraintLayout constraintLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = button;
        this.x = constraintLayout;
        this.y = recyclerView;
        this.z = swipeRefreshLayout;
        this.A = olcToolbar;
    }
}
