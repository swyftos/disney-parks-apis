package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: BottomSheetCategorySelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class T0 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f52839w;

    protected T0(Object obj, View view, int i10, RecyclerView recyclerView) {
        super(obj, view, i10);
        this.f52839w = recyclerView;
    }

    public static T0 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static T0 E(LayoutInflater layoutInflater, Object obj) {
        return (T0) ViewDataBinding.q(layoutInflater, R$layout.bottom_sheet_category_select, null, false, obj);
    }
}
