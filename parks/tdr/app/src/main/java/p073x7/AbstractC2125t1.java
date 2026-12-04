package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: x7.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2125t1 extends ViewDataBinding {
    public final TextView w;
    public final FacilityIconView x;
    public final TextView y;
    public final TextView z;

    protected AbstractC2125t1(Object obj, View view, int i, TextView textView, FacilityIconView facilityIconView, TextView textView2, TextView textView3) {
        super(obj, view, i);
        this.w = textView;
        this.x = facilityIconView;
        this.y = textView2;
        this.z = textView3;
    }

    public static AbstractC2125t1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static AbstractC2125t1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (AbstractC2125t1) ViewDataBinding.q(layoutInflater, R$layout.custom_entry_request_select, viewGroup, z, obj);
    }
}
