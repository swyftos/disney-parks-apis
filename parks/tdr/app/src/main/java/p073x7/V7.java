package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: ListItemStandbyPassTimeSelectItemTimeRangeBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V7 extends ViewDataBinding {
    public final TextView w;
    public final RadioButton x;

    protected V7(Object obj, View view, int i, TextView textView, RadioButton radioButton) {
        super(obj, view, i);
        this.w = textView;
        this.x = radioButton;
    }

    public static V7 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static V7 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (V7) ViewDataBinding.q(layoutInflater, R$layout.list_item_standby_pass_time_select_item_time_range, viewGroup, z, obj);
    }
}
