package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: ListItemStandbyPassTimeSelectItemTimeRangeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class T7 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f52884w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RadioButton f52885x;

    protected T7(Object obj, View view, int i10, TextView textView, RadioButton radioButton) {
        super(obj, view, i10);
        this.f52884w = textView;
        this.f52885x = radioButton;
    }

    public static T7 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static T7 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (T7) ViewDataBinding.q(layoutInflater, R$layout.list_item_standby_pass_time_select_item_time_range, viewGroup, z10, obj);
    }
}
