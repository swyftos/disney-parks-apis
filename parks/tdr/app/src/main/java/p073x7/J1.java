package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.airbnb.lottie.LottieAnimationView;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomFastPassInfoBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class J1 extends ViewDataBinding {
    public final CardView A;
    public final ImageView B;
    public final ImageView C;
    public final Guideline D;
    public final Guideline E;
    public final Guideline F;
    public final ConstraintLayout G;
    public final TextView H;
    public final LottieAnimationView I;
    public final ImageView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final ConstraintLayout w;
    public final TextView x;
    public final ImageView y;
    public final TextView z;

    protected J1(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, CardView cardView, ImageView imageView2, ImageView imageView3, Guideline guideline, Guideline guideline2, Guideline guideline3, ConstraintLayout constraintLayout2, TextView textView3, LottieAnimationView lottieAnimationView, ImageView imageView4, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = textView;
        this.y = imageView;
        this.z = textView2;
        this.A = cardView;
        this.B = imageView2;
        this.C = imageView3;
        this.D = guideline;
        this.E = guideline2;
        this.F = guideline3;
        this.G = constraintLayout2;
        this.H = textView3;
        this.I = lottieAnimationView;
        this.J = imageView4;
        this.K = textView4;
        this.L = textView5;
        this.M = textView6;
        this.N = textView7;
        this.O = textView8;
        this.P = textView9;
        this.Q = textView10;
    }

    public static J1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static J1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (J1) ViewDataBinding.q(layoutInflater, R$layout.custom_fast_pass_info, viewGroup, z, obj);
    }
}
