package p256t7;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class H1 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final CardView f52132A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final ImageView f52133B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final ImageView f52134C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Guideline f52135D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Guideline f52136E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Guideline f52137F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final ConstraintLayout f52138G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final TextView f52139H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final LottieAnimationView f52140I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final ImageView f52141J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final TextView f52142K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final TextView f52143L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final TextView f52144M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public final TextView f52145N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public final TextView f52146O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public final TextView f52147P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final TextView f52148Q;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52149w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52150x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f52151y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52152z;

    protected H1(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2, CardView cardView, ImageView imageView2, ImageView imageView3, Guideline guideline, Guideline guideline2, Guideline guideline3, ConstraintLayout constraintLayout2, TextView textView3, LottieAnimationView lottieAnimationView, ImageView imageView4, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10) {
        super(obj, view, i10);
        this.f52149w = constraintLayout;
        this.f52150x = textView;
        this.f52151y = imageView;
        this.f52152z = textView2;
        this.f52132A = cardView;
        this.f52133B = imageView2;
        this.f52134C = imageView3;
        this.f52135D = guideline;
        this.f52136E = guideline2;
        this.f52137F = guideline3;
        this.f52138G = constraintLayout2;
        this.f52139H = textView3;
        this.f52140I = lottieAnimationView;
        this.f52141J = imageView4;
        this.f52142K = textView4;
        this.f52143L = textView5;
        this.f52144M = textView6;
        this.f52145N = textView7;
        this.f52146O = textView8;
        this.f52147P = textView9;
        this.f52148Q = textView10;
    }

    public static H1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        return E(layoutInflater, viewGroup, z10, f.d());
    }

    @Deprecated
    public static H1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (H1) ViewDataBinding.q(layoutInflater, R$layout.custom_fast_pass_info, viewGroup, z10, obj);
    }
}
