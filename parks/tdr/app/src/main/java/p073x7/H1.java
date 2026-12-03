package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomFacilitySuspentionsDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class H1 extends ViewDataBinding {
    public final TextView w;
    public final TextView x;

    protected H1(Object obj, View view, int i, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.w = textView;
        this.x = textView2;
    }

    public static H1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static H1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (H1) ViewDataBinding.q(layoutInflater, R$layout.custom_facility_suspentions_detail, viewGroup, z, obj);
    }
}
