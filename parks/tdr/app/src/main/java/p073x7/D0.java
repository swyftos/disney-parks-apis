package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityTpsTicketSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class D0 extends ViewDataBinding {
    public final RecyclerView A;
    public final OlcToolbar B;
    public final ConstraintLayout w;
    public final LocationTabLayoutView x;
    public final Button y;
    public final SwipeRefreshLayout z;

    protected D0(Object obj, View view, int i, ConstraintLayout constraintLayout, LocationTabLayoutView locationTabLayoutView, Button button, SwipeRefreshLayout swipeRefreshLayout, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = locationTabLayoutView;
        this.y = button;
        this.z = swipeRefreshLayout;
        this.A = recyclerView;
        this.B = olcToolbar;
    }

    public static D0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static D0 E(LayoutInflater layoutInflater, Object obj) {
        return (D0) ViewDataBinding.q(layoutInflater, R$layout.activity_tps_ticket_select, (ViewGroup) null, false, obj);
    }
}
