package p073x7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: renamed from: x7.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInInformationListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2037j2 extends ViewDataBinding {
    public final RecyclerView w;
    public final SwipeRefreshLayout x;
    public final TextView y;

    protected AbstractC2037j2(Object obj, View view, int i, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView) {
        super(obj, view, i);
        this.w = recyclerView;
        this.x = swipeRefreshLayout;
        this.y = textView;
    }
}
