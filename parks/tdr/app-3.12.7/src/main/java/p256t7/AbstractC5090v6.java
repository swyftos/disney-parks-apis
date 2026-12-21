package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LocationTabLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.v6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTicketSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5090v6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RecyclerView f54232A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f54233B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final View f54234C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FrameLayout f54235w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f54236x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final SwipeRefreshLayout f54237y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final LocationTabLayoutView f54238z;

    protected AbstractC5090v6(Object obj, View view, int i10, FrameLayout frameLayout, TextView textView, SwipeRefreshLayout swipeRefreshLayout, LocationTabLayoutView locationTabLayoutView, RecyclerView recyclerView, OlcToolbar olcToolbar, View view2) {
        super(obj, view, i10);
        this.f54235w = frameLayout;
        this.f54236x = textView;
        this.f54237y = swipeRefreshLayout;
        this.f54238z = locationTabLayoutView;
        this.f54232A = recyclerView;
        this.f54233B = olcToolbar;
        this.f54234C = view2;
    }

    public static AbstractC5090v6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5090v6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5090v6) ViewDataBinding.q(layoutInflater, R$layout.fragment_ticket_select, null, false, obj);
    }
}
