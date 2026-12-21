package p256t7;

import android.view.LayoutInflater;
import android.view.View;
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

/* JADX INFO: renamed from: t7.b6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessConfirmScreenBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4911b6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Guideline f53188A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Guideline f53189B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53190C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ConstraintLayout f53191D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final View f53192E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final TextView f53193F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ConstraintLayout f53194G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final View f53195H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final ScrollView f53196I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final View f53197J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final View f53198K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final OlcToolbar f53199L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final PremierAccessConfirmUseTimeAndTicketView f53200M;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityIconView f53201w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53202x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ConstraintLayout f53203y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final View f53204z;

    protected AbstractC4911b6(Object obj, View view, int i10, FacilityIconView facilityIconView, TextView textView, ConstraintLayout constraintLayout, View view2, Guideline guideline, Guideline guideline2, TextView textView2, ConstraintLayout constraintLayout2, View view3, TextView textView3, ConstraintLayout constraintLayout3, View view4, ScrollView scrollView, View view5, View view6, OlcToolbar olcToolbar, PremierAccessConfirmUseTimeAndTicketView premierAccessConfirmUseTimeAndTicketView) {
        super(obj, view, i10);
        this.f53201w = facilityIconView;
        this.f53202x = textView;
        this.f53203y = constraintLayout;
        this.f53204z = view2;
        this.f53188A = guideline;
        this.f53189B = guideline2;
        this.f53190C = textView2;
        this.f53191D = constraintLayout2;
        this.f53192E = view3;
        this.f53193F = textView3;
        this.f53194G = constraintLayout3;
        this.f53195H = view4;
        this.f53196I = scrollView;
        this.f53197J = view5;
        this.f53198K = view6;
        this.f53199L = olcToolbar;
        this.f53200M = premierAccessConfirmUseTimeAndTicketView;
    }

    public static AbstractC4911b6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC4911b6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC4911b6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_confirm_screen, null, false, obj);
    }
}
