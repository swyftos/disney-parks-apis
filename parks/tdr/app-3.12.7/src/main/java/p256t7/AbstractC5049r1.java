package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: renamed from: t7.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomEntryRequestSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5049r1 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f53971w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FacilityIconView f53972x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53973y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53974z;

    protected AbstractC5049r1(Object obj, View view, int i10, TextView textView, FacilityIconView facilityIconView, TextView textView2, TextView textView3) {
        super(obj, view, i10);
        this.f53971w = textView;
        this.f53972x = facilityIconView;
        this.f53973y = textView2;
        this.f53974z = textView3;
    }

    public static AbstractC5049r1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static AbstractC5049r1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AbstractC5049r1) ViewDataBinding.q(layoutInflater, R$layout.custom_entry_request_select, viewGroup, z10, obj);
    }
}
