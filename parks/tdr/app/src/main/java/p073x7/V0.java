package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: BottomSheetDateSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V0 extends ViewDataBinding {
    public final RecyclerView w;

    protected V0(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.w = recyclerView;
    }

    public static V0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static V0 E(LayoutInflater layoutInflater, Object obj) {
        return (V0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_date_select, (ViewGroup) null, false, obj);
    }
}
