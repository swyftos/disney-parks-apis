package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.d5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTicketSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1986d5 extends ViewDataBinding {
    public final OlcToolbar A;
    public final TextView w;
    public final SwipeRefreshLayout x;
    public final LocationTabLayoutView y;
    public final RecyclerView z;

    protected AbstractC1986d5(Object obj, View view, int i, TextView textView, SwipeRefreshLayout swipeRefreshLayout, LocationTabLayoutView locationTabLayoutView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = swipeRefreshLayout;
        this.y = locationTabLayoutView;
        this.z = recyclerView;
        this.A = olcToolbar;
    }

    public static AbstractC1986d5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC1986d5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC1986d5) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_ticket_select, (ViewGroup) null, false, obj);
    }
}
