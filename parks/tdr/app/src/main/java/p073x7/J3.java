package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: CustomTimeSelectHeaderBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class J3 extends ViewDataBinding {
    public final View w;
    public final FacilityIconView x;
    public final TextView y;

    protected J3(Object obj, View view, int i, View view2, FacilityIconView facilityIconView, TextView textView) {
        super(obj, view, i);
        this.w = view2;
        this.x = facilityIconView;
        this.y = textView;
    }

    public static J3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static J3 E(LayoutInflater layoutInflater, Object obj) {
        return (J3) ViewDataBinding.q(layoutInflater, R$layout.custom_time_select_header, (ViewGroup) null, false, obj);
    }
}
