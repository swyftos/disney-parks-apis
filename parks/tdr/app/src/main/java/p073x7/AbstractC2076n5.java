package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: renamed from: x7.n5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilityDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2076n5 extends ViewDataBinding {
    public final ScrollView A;
    public final LinearLayout B;
    public final ImageView C;
    public final FrameLayout D;
    public final LinearLayout E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final TextView H;
    public final TextView I;
    public final LinearLayout J;
    public final LinearLayout K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final LinearLayout w;
    public final ImageButton x;
    public final Button y;
    public final Space z;

    protected AbstractC2076n5(Object obj, View view, int i, LinearLayout linearLayout, ImageButton imageButton, Button button, Space space, ScrollView scrollView, LinearLayout linearLayout2, ImageView imageView, FrameLayout frameLayout, LinearLayout linearLayout3, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView, TextView textView2, LinearLayout linearLayout6, LinearLayout linearLayout7, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = imageButton;
        this.y = button;
        this.z = space;
        this.A = scrollView;
        this.B = linearLayout2;
        this.C = imageView;
        this.D = frameLayout;
        this.E = linearLayout3;
        this.F = linearLayout4;
        this.G = linearLayout5;
        this.H = textView;
        this.I = textView2;
        this.J = linearLayout6;
        this.K = linearLayout7;
        this.L = textView3;
        this.M = textView4;
        this.N = textView5;
        this.O = textView6;
        this.P = textView7;
        this.Q = textView8;
        this.R = textView9;
    }

    public static AbstractC2076n5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2076n5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2076n5) ViewDataBinding.q(layoutInflater, R$layout.fragment_facility_detail, (ViewGroup) null, false, obj);
    }
}
