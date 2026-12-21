package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: t7.r3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomStandbyPassTimeSelectItemBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5051r3 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f53979w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53980x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53981y;

    protected AbstractC5051r3(Object obj, View view, int i10, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f53979w = recyclerView;
        this.f53980x = textView;
        this.f53981y = textView2;
    }

    public static AbstractC5051r3 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5051r3 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5051r3) ViewDataBinding.q(layoutInflater, R$layout.custom_standby_pass_time_select_item, viewGroup, z10, obj);
    }
}
