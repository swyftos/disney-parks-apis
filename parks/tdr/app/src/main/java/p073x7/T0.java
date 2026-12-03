package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: BottomSheetCategorySelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T0 extends ViewDataBinding {
    public final RecyclerView w;

    protected T0(Object obj, View view, int i, RecyclerView recyclerView) {
        super(obj, view, i);
        this.w = recyclerView;
    }

    public static T0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static T0 E(LayoutInflater layoutInflater, Object obj) {
        return (T0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_category_select, (ViewGroup) null, false, obj);
    }
}
