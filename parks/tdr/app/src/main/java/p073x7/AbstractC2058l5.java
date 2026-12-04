package p073x7;

import android.view.View;
import android.widget.Button;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.l5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareRoomKeyUserSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2058l5 extends ViewDataBinding {
    public final Button w;
    public final RecyclerView x;
    public final SwipeRefreshLayout y;
    public final OlcToolbar z;

    protected AbstractC2058l5(Object obj, View view, int i, Button button, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = button;
        this.x = recyclerView;
        this.y = swipeRefreshLayout;
        this.z = olcToolbar;
    }
}
