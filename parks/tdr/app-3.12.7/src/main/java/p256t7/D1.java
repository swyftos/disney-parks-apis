package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomFacilitySuspensionsBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class D1 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinearLayout f52001w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52002x;

    protected D1(Object obj, View view, int i10, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i10);
        this.f52001w = linearLayout;
        this.f52002x = textView;
    }

    public static D1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static D1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (D1) ViewDataBinding.q(layoutInflater, R$layout.custom_facility_suspensions, viewGroup, z10, obj);
    }
}
