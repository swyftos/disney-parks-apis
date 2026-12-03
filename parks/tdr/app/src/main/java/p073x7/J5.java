package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class J5 extends ViewDataBinding {
    public final ConstraintLayout A;
    public final TextView B;
    public final LinkTextView C;
    public final TextView D;
    public final TextView E;
    public final LinkTextView F;
    public final TextView G;
    public final Space H;
    public final TableLayout I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final Button w;
    public final Button x;
    public final ImageView y;
    public final TextView z;

    protected J5(Object obj, View view, int i, Button button, Button button2, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, TextView textView2, LinkTextView linkTextView, TextView textView3, TextView textView4, LinkTextView linkTextView2, TextView textView5, Space space, TableLayout tableLayout, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        super(obj, view, i);
        this.w = button;
        this.x = button2;
        this.y = imageView;
        this.z = textView;
        this.A = constraintLayout;
        this.B = textView2;
        this.C = linkTextView;
        this.D = textView3;
        this.E = textView4;
        this.F = linkTextView2;
        this.G = textView5;
        this.H = space;
        this.I = tableLayout;
        this.J = textView6;
        this.K = textView7;
        this.L = textView8;
        this.M = textView9;
    }

    public static J5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static J5 E(LayoutInflater layoutInflater, Object obj) {
        return (J5) ViewDataBinding.q(layoutInflater, R$layout.fragment_order_complete, (ViewGroup) null, false, obj);
    }
}
