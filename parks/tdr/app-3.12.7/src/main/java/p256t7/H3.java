package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: CustomTimeSelectHeaderBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class H3 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final View f52156w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FacilityIconView f52157x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52158y;

    protected H3(Object obj, View view, int i10, View view2, FacilityIconView facilityIconView, TextView textView) {
        super(obj, view, i10);
        this.f52156w = view2;
        this.f52157x = facilityIconView;
        this.f52158y = textView;
    }

    public static H3 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static H3 E(LayoutInflater layoutInflater, Object obj) {
        return (H3) ViewDataBinding.q(layoutInflater, R$layout.custom_time_select_header, null, false, obj);
    }
}
