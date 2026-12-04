package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.ReservationExplanationItemView;

/* JADX INFO: renamed from: x7.p6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPriorityPassConfirmScreenBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2095p6 extends ViewDataBinding {
    public final LinearLayout A;
    public final View B;
    public final TextView C;
    public final ReservationExplanationItemView D;
    public final View E;
    public final OlcToolbar F;
    public final TextView G;
    public final TextView H;
    public final View I;
    public final TextView J;
    public final FacilityIconView w;
    public final TextView x;
    public final ScrollView y;
    public final TextView z;

    protected AbstractC2095p6(Object obj, View view, int i, FacilityIconView facilityIconView, TextView textView, ScrollView scrollView, TextView textView2, LinearLayout linearLayout, View view2, TextView textView3, ReservationExplanationItemView reservationExplanationItemView, View view3, OlcToolbar olcToolbar, TextView textView4, TextView textView5, View view4, TextView textView6) {
        super(obj, view, i);
        this.w = facilityIconView;
        this.x = textView;
        this.y = scrollView;
        this.z = textView2;
        this.A = linearLayout;
        this.B = view2;
        this.C = textView3;
        this.D = reservationExplanationItemView;
        this.E = view3;
        this.F = olcToolbar;
        this.G = textView4;
        this.H = textView5;
        this.I = view4;
        this.J = textView6;
    }

    public static AbstractC2095p6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2095p6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2095p6) ViewDataBinding.q(layoutInflater, R$layout.fragment_priority_pass_confirm_screen, (ViewGroup) null, false, obj);
    }
}
