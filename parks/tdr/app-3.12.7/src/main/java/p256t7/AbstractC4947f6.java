package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: t7.f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectAreaBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4947f6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final TextView f53396A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final RecyclerView f53397B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53398C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f53399D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final View f53400E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final OlcToolbar f53401F;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ImageView f53402w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final FacilityIconView f53403x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ConstraintLayout f53404y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53405z;

    protected AbstractC4947f6(Object obj, View view, int i10, ImageView imageView, FacilityIconView facilityIconView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, RecyclerView recyclerView, TextView textView3, TextView textView4, View view2, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53402w = imageView;
        this.f53403x = facilityIconView;
        this.f53404y = constraintLayout;
        this.f53405z = textView;
        this.f53396A = textView2;
        this.f53397B = recyclerView;
        this.f53398C = textView3;
        this.f53399D = textView4;
        this.f53400E = view2;
        this.f53401F = olcToolbar;
    }

    public static AbstractC4947f6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4947f6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4947f6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_select_area, null, false, obj);
    }
}
