package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.LinkTextView;

/* JADX INFO: compiled from: FragmentOrderCompleteBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class H5 extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ConstraintLayout f52162A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final TextView f52163B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final LinkTextView f52164C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final TextView f52165D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final TextView f52166E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final LinkTextView f52167F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final TextView f52168G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final Space f52169H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final TableLayout f52170I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public final TextView f52171J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public final TextView f52172K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final TextView f52173L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final TextView f52174M;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Button f52175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Button f52176x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f52177y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f52178z;

    protected H5(Object obj, View view, int i10, Button button, Button button2, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, TextView textView2, LinkTextView linkTextView, TextView textView3, TextView textView4, LinkTextView linkTextView2, TextView textView5, Space space, TableLayout tableLayout, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i10);
        this.f52175w = button;
        this.f52176x = button2;
        this.f52177y = imageView;
        this.f52178z = textView;
        this.f52162A = constraintLayout;
        this.f52163B = textView2;
        this.f52164C = linkTextView;
        this.f52165D = textView3;
        this.f52166E = textView4;
        this.f52167F = linkTextView2;
        this.f52168G = textView5;
        this.f52169H = space;
        this.f52170I = tableLayout;
        this.f52171J = textView6;
        this.f52172K = textView7;
        this.f52173L = textView8;
        this.f52174M = textView9;
    }

    public static H5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static H5 E(LayoutInflater layoutInflater, Object obj) {
        return (H5) ViewDataBinding.q(layoutInflater, R$layout.fragment_order_complete, null, false, obj);
    }
}
