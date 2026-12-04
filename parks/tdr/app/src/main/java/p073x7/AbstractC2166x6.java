package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.x6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTicketSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2166x6 extends ViewDataBinding {
    public final RecyclerView A;
    public final OlcToolbar B;
    public final View C;
    public final FrameLayout w;
    public final TextView x;
    public final SwipeRefreshLayout y;
    public final LocationTabLayoutView z;

    protected AbstractC2166x6(Object obj, View view, int i, FrameLayout frameLayout, TextView textView, SwipeRefreshLayout swipeRefreshLayout, LocationTabLayoutView locationTabLayoutView, RecyclerView recyclerView, OlcToolbar olcToolbar, View view2) {
        super(obj, view, i);
        this.w = frameLayout;
        this.x = textView;
        this.y = swipeRefreshLayout;
        this.z = locationTabLayoutView;
        this.A = recyclerView;
        this.B = olcToolbar;
        this.C = view2;
    }

    public static AbstractC2166x6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2166x6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2166x6) ViewDataBinding.q(layoutInflater, R$layout.fragment_ticket_select, (ViewGroup) null, false, obj);
    }
}
