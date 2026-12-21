package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTicketSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4910b5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f53183A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53184w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SwipeRefreshLayout f53185x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LocationTabLayoutView f53186y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RecyclerView f53187z;

    protected AbstractC4910b5(Object obj, View view, int i10, TextView textView, SwipeRefreshLayout swipeRefreshLayout, LocationTabLayoutView locationTabLayoutView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53184w = textView;
        this.f53185x = swipeRefreshLayout;
        this.f53186y = locationTabLayoutView;
        this.f53187z = recyclerView;
        this.f53183A = olcToolbar;
    }

    public static AbstractC4910b5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4910b5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4910b5) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_ticket_select, null, false, obj);
    }
}
