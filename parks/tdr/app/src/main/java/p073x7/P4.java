package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;

/* JADX INFO: compiled from: FragmentEntertainmentDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class P4 extends ViewDataBinding {
    public final ConstraintLayout A;
    public final Button B;
    public final TextView C;
    public final LinearLayout D;
    public final FacilityDetailTopView E;
    public final TextView F;
    public final Button G;
    public final LinearLayout H;
    public final TextView I;
    public final LinearLayout J;
    public final LinearLayout K;
    public final TextView L;
    public final LinearLayout M;
    public final Button N;
    public final TextView O;
    public final Button P;
    public final TextView w;
    public final TextView x;
    public final LinearLayout y;
    public final ImageButton z;

    protected P4(Object obj, View view, int i, TextView textView, TextView textView2, LinearLayout linearLayout, ImageButton imageButton, ConstraintLayout constraintLayout, Button button, TextView textView3, LinearLayout linearLayout2, FacilityDetailTopView facilityDetailTopView, TextView textView4, Button button2, LinearLayout linearLayout3, TextView textView5, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView6, LinearLayout linearLayout6, Button button3, TextView textView7, Button button4) {
        super(obj, view, i);
        this.w = textView;
        this.x = textView2;
        this.y = linearLayout;
        this.z = imageButton;
        this.A = constraintLayout;
        this.B = button;
        this.C = textView3;
        this.D = linearLayout2;
        this.E = facilityDetailTopView;
        this.F = textView4;
        this.G = button2;
        this.H = linearLayout3;
        this.I = textView5;
        this.J = linearLayout4;
        this.K = linearLayout5;
        this.L = textView6;
        this.M = linearLayout6;
        this.N = button3;
        this.O = textView7;
        this.P = button4;
    }

    public static P4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static P4 E(LayoutInflater layoutInflater, Object obj) {
        return (P4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entertainment_detail, (ViewGroup) null, false, obj);
    }
}
