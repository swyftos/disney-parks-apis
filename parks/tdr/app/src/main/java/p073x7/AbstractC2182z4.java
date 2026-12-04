package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.z4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentAttractionDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2182z4 extends ViewDataBinding {
    public final LinearLayout A;
    public final FacilityDetailTopView B;
    public final TextView C;
    public final Button D;
    public final LinearLayout E;
    public final TextView F;
    public final LinearLayout G;
    public final LinearLayout H;
    public final TextView I;
    public final Button J;
    public final TextView K;
    public final Button L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final Button P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final OlcToolbar S;
    public final TextView w;
    public final LinearLayout x;
    public final ConstraintLayout y;
    public final Button z;

    protected AbstractC2182z4(Object obj, View view, int i, TextView textView, LinearLayout linearLayout, ConstraintLayout constraintLayout, Button button, LinearLayout linearLayout2, FacilityDetailTopView facilityDetailTopView, TextView textView2, Button button2, LinearLayout linearLayout3, TextView textView3, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView4, Button button3, TextView textView5, Button button4, TextView textView6, TextView textView7, TextView textView8, Button button5, LinearLayout linearLayout6, LinearLayout linearLayout7, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = textView;
        this.x = linearLayout;
        this.y = constraintLayout;
        this.z = button;
        this.A = linearLayout2;
        this.B = facilityDetailTopView;
        this.C = textView2;
        this.D = button2;
        this.E = linearLayout3;
        this.F = textView3;
        this.G = linearLayout4;
        this.H = linearLayout5;
        this.I = textView4;
        this.J = button3;
        this.K = textView5;
        this.L = button4;
        this.M = textView6;
        this.N = textView7;
        this.O = textView8;
        this.P = button5;
        this.Q = linearLayout6;
        this.R = linearLayout7;
        this.S = olcToolbar;
    }

    public static AbstractC2182z4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2182z4 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2182z4) ViewDataBinding.q(layoutInflater, R$layout.fragment_attraction_detail, (ViewGroup) null, false, obj);
    }
}
