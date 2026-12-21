package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: BottomSheetRouteSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class X0 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f52999w;

    protected X0(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f52999w = recyclerView;
    }

    public static X0 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static X0 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (X0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_route_select, viewGroup, z10, obj);
    }
}
