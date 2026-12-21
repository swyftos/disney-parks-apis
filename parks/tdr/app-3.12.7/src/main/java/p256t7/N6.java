package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;

/* JADX INFO: compiled from: ListItemCardAttractionBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class N6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f52570A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52571B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f52572C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f52573D;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final CardView f52574w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final ConstraintLayout f52575x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final FacilityIconView f52576y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52577z;

    protected N6(Object obj, View view, int i10, CardView cardView, ConstraintLayout constraintLayout, FacilityIconView facilityIconView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i10);
        this.f52574w = cardView;
        this.f52575x = constraintLayout;
        this.f52576y = facilityIconView;
        this.f52577z = textView;
        this.f52570A = textView2;
        this.f52571B = textView3;
        this.f52572C = textView4;
        this.f52573D = textView5;
    }

    public static N6 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static N6 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (N6) ViewDataBinding.q(layoutInflater, R$layout.list_item_card_attraction, viewGroup, z10, obj);
    }
}
