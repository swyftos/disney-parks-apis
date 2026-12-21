package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: CustomFastpassAvailableBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class J1 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityIconView f52244w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52245x;

    protected J1(Object obj, View view, int i10, FacilityIconView facilityIconView, TextView textView) {
        super(obj, view, i10);
        this.f52244w = facilityIconView;
        this.f52245x = textView;
    }

    public static J1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static J1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (J1) ViewDataBinding.q(layoutInflater, R$layout.custom_fastpass_available, viewGroup, z10, obj);
    }
}
