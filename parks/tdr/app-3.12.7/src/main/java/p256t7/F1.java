package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomFacilitySuspentionsDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class F1 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f52073w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52074x;

    protected F1(Object obj, View view, int i10, TextView textView, TextView textView2) {
        super(obj, view, i10);
        this.f52073w = textView;
        this.f52074x = textView2;
    }

    public static F1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static F1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (F1) ViewDataBinding.q(layoutInflater, R$layout.custom_facility_suspentions_detail, viewGroup, z10, obj);
    }
}
