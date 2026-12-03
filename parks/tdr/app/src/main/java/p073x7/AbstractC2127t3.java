package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomStandbyPassTimeSelectItemBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2127t3 extends ViewDataBinding {
    public final RecyclerView w;
    public final TextView x;
    public final TextView y;

    protected AbstractC2127t3(Object obj, View view, int i, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = recyclerView;
        this.x = textView;
        this.y = textView2;
    }

    public static AbstractC2127t3 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2127t3 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2127t3) ViewDataBinding.q(layoutInflater, R$layout.custom_standby_pass_time_select_item, viewGroup, z, obj);
    }
}
