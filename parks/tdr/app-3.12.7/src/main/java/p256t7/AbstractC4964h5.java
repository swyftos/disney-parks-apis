package p256t7;

import android.view.View;
import android.widget.Button;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentExperienceShareRoomKeyUserListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4964h5 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f53468w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RecyclerView f53469x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final SwipeRefreshLayout f53470y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final OlcToolbar f53471z;

    protected AbstractC4964h5(Object obj, View view, int i10, Button button, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53468w = button;
        this.f53469x = recyclerView;
        this.f53470y = swipeRefreshLayout;
        this.f53471z = olcToolbar;
    }
}
