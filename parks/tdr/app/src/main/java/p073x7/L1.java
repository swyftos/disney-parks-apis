package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: CustomFastpassAvailableBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class L1 extends ViewDataBinding {
    public final FacilityIconView w;
    public final TextView x;

    protected L1(Object obj, View view, int i, FacilityIconView facilityIconView, TextView textView) {
        super(obj, view, i);
        this.w = facilityIconView;
        this.x = textView;
    }

    public static L1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static L1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (L1) ViewDataBinding.q(layoutInflater, R$layout.custom_fastpass_available, viewGroup, z, obj);
    }
}
