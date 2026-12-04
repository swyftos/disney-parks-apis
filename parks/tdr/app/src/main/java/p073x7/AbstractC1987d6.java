package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.premieraccess.PremierAccessConfirmUseTimeAndTicketView;

/* JADX INFO: renamed from: x7.d6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessConfirmScreenBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1987d6 extends ViewDataBinding {
    public final Guideline A;
    public final Guideline B;
    public final TextView C;
    public final ConstraintLayout D;
    public final View E;
    public final TextView F;
    public final ConstraintLayout G;
    public final View H;
    public final ScrollView I;
    public final View J;
    public final View K;
    public final OlcToolbar L;
    public final PremierAccessConfirmUseTimeAndTicketView M;
    public final FacilityIconView w;
    public final TextView x;
    public final ConstraintLayout y;
    public final View z;

    protected AbstractC1987d6(Object obj, View view, int i, FacilityIconView facilityIconView, TextView textView, ConstraintLayout constraintLayout, View view2, Guideline guideline, Guideline guideline2, TextView textView2, ConstraintLayout constraintLayout2, View view3, TextView textView3, ConstraintLayout constraintLayout3, View view4, ScrollView scrollView, View view5, View view6, OlcToolbar olcToolbar, PremierAccessConfirmUseTimeAndTicketView premierAccessConfirmUseTimeAndTicketView) {
        super(obj, view, i);
        this.w = facilityIconView;
        this.x = textView;
        this.y = constraintLayout;
        this.z = view2;
        this.A = guideline;
        this.B = guideline2;
        this.C = textView2;
        this.D = constraintLayout2;
        this.E = view3;
        this.F = textView3;
        this.G = constraintLayout3;
        this.H = view4;
        this.I = scrollView;
        this.J = view5;
        this.K = view6;
        this.L = olcToolbar;
        this.M = premierAccessConfirmUseTimeAndTicketView;
    }

    public static AbstractC1987d6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC1987d6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC1987d6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_confirm_screen, (ViewGroup) null, false, obj);
    }
}
