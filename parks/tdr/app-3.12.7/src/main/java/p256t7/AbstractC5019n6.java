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

/* JADX INFO: renamed from: t7.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPriorityPassConfirmScreenBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC5019n6 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final LinearLayout f53804A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final View f53805B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final TextView f53806C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final ReservationExplanationItemView f53807D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final View f53808E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final OlcToolbar f53809F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f53810G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final TextView f53811H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final View f53812I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f53813J;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final FacilityIconView f53814w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53815x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ScrollView f53816y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f53817z;

    protected AbstractC5019n6(Object obj, View view, int i10, FacilityIconView facilityIconView, TextView textView, ScrollView scrollView, TextView textView2, LinearLayout linearLayout, View view2, TextView textView3, ReservationExplanationItemView reservationExplanationItemView, View view3, OlcToolbar olcToolbar, TextView textView4, TextView textView5, View view4, TextView textView6) {
        super(obj, view, i10);
        this.f53814w = facilityIconView;
        this.f53815x = textView;
        this.f53816y = scrollView;
        this.f53817z = textView2;
        this.f53804A = linearLayout;
        this.f53805B = view2;
        this.f53806C = textView3;
        this.f53807D = reservationExplanationItemView;
        this.f53808E = view3;
        this.f53809F = olcToolbar;
        this.f53810G = textView4;
        this.f53811H = textView5;
        this.f53812I = view4;
        this.f53813J = textView6;
    }

    public static AbstractC5019n6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC5019n6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC5019n6) ViewDataBinding.q(layoutInflater, R$layout.fragment_priority_pass_confirm_screen, null, false, obj);
    }
}
