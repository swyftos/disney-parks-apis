package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: BottomSheetDateSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class V0 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f52921w;

    protected V0(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f52921w = recyclerView;
    }

    public static V0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static V0 E(LayoutInflater layoutInflater, Object obj) {
        return (V0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_date_select, null, false, obj);
    }
}
