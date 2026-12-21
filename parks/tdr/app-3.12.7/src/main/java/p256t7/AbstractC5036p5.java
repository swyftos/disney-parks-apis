package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;

/* JADX INFO: renamed from: t7.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFastpassConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5036p5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final LinearLayout f53902A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final View f53903B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53904C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ReservationExplanationItemView f53905D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final View f53906E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final OlcToolbar f53907F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f53908G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final TextView f53909H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final View f53910I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f53911J;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityIconView f53912w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53913x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ScrollView f53914y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53915z;

    protected AbstractC5036p5(Object obj, View view, int i10, FacilityIconView facilityIconView, TextView textView, ScrollView scrollView, TextView textView2, LinearLayout linearLayout, View view2, TextView textView3, ReservationExplanationItemView reservationExplanationItemView, View view3, OlcToolbar olcToolbar, TextView textView4, TextView textView5, View view4, TextView textView6) {
        super(obj, view, i10);
        this.f53912w = facilityIconView;
        this.f53913x = textView;
        this.f53914y = scrollView;
        this.f53915z = textView2;
        this.f53902A = linearLayout;
        this.f53903B = view2;
        this.f53904C = textView3;
        this.f53905D = reservationExplanationItemView;
        this.f53906E = view3;
        this.f53907F = olcToolbar;
        this.f53908G = textView4;
        this.f53909H = textView5;
        this.f53910I = view4;
        this.f53911J = textView6;
    }

    public static AbstractC5036p5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5036p5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5036p5) ViewDataBinding.q(layoutInflater, R$layout.fragment_fastpass_confirm, null, false, obj);
    }
}
