package p256t7;

import android.view.LayoutInflater;
import android.view.View;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D0 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final RecyclerView f51995A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final OlcToolbar f51996B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f51997w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final LocationTabLayoutView f51998x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Button f51999y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SwipeRefreshLayout f52000z;

    protected D0(Object obj, View view, int i10, ConstraintLayout constraintLayout, LocationTabLayoutView locationTabLayoutView, Button button, SwipeRefreshLayout swipeRefreshLayout, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f51997w = constraintLayout;
        this.f51998x = locationTabLayoutView;
        this.f51999y = button;
        this.f52000z = swipeRefreshLayout;
        this.f51995A = recyclerView;
        this.f51996B = olcToolbar;
    }

    public static D0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static D0 E(LayoutInflater layoutInflater, Object obj) {
        return (D0) ViewDataBinding.q(layoutInflater, R$layout.activity_tps_ticket_select, null, false, obj);
    }
}
