package p073x7;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;
import jp.tokyodisneyresort.portalapp.ui.main.my.OlcHorizontalMenuRecyclerView;

/* JADX INFO: compiled from: CustomRestaurantDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Z2 extends ViewDataBinding {
    public final LinearLayout A;
    public final LinearLayout B;
    public final OlcHorizontalMenuRecyclerView C;
    public final TextView D;
    public final TextView E;
    public final TextView F;
    public final LinearLayout G;
    public final TextView H;
    public final LinearLayout I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final TextView M;
    public final FacilityDetailTopView N;
    public final ImageButton w;
    public final Space x;
    public final ScrollView y;
    public final LinearLayout z;

    protected Z2(Object obj, View view, int i, ImageButton imageButton, Space space, ScrollView scrollView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, OlcHorizontalMenuRecyclerView olcHorizontalMenuRecyclerView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout4, TextView textView4, LinearLayout linearLayout5, TextView textView5, TextView textView6, TextView textView7, TextView textView8, FacilityDetailTopView facilityDetailTopView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = space;
        this.y = scrollView;
        this.z = linearLayout;
        this.A = linearLayout2;
        this.B = linearLayout3;
        this.C = olcHorizontalMenuRecyclerView;
        this.D = textView;
        this.E = textView2;
        this.F = textView3;
        this.G = linearLayout4;
        this.H = textView4;
        this.I = linearLayout5;
        this.J = textView5;
        this.K = textView6;
        this.L = textView7;
        this.M = textView8;
        this.N = facilityDetailTopView;
    }
}
