package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemAttractionBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class H6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f52179A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52180B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f52181C;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52182w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FacilityIconView f52183x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f52184y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52185z;

    protected H6(Object obj, View view, int i10, ConstraintLayout constraintLayout, FacilityIconView facilityIconView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.f52182w = constraintLayout;
        this.f52183x = facilityIconView;
        this.f52184y = textView;
        this.f52185z = textView2;
        this.f52179A = textView3;
        this.f52180B = textView4;
        this.f52181C = textView5;
    }

    public static H6 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static H6 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (H6) ViewDataBinding.q(layoutInflater, R$layout.list_item_attraction, viewGroup, z10, obj);
    }
}
