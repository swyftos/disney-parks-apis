package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityDetailTopView;

/* JADX INFO: compiled from: FragmentEntryRequestDetailBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class V4 extends ViewDataBinding {
    public final LinearLayout A;
    public final LinearLayout B;
    public final LinearLayout C;
    public final LinearLayout D;
    public final TextView E;
    public final TextView F;
    public final LinearLayout G;
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final FacilityDetailTopView M;
    public final ImageButton w;
    public final Button x;
    public final Space y;
    public final ScrollView z;

    protected V4(Object obj, View view, int i, ImageButton imageButton, Button button, Space space, ScrollView scrollView, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, LinearLayout linearLayout4, TextView textView, TextView textView2, LinearLayout linearLayout5, LinearLayout linearLayout6, TextView textView3, TextView textView4, TextView textView5, TextView textView6, FacilityDetailTopView facilityDetailTopView) {
        super(obj, view, i);
        this.w = imageButton;
        this.x = button;
        this.y = space;
        this.z = scrollView;
        this.A = linearLayout;
        this.B = linearLayout2;
        this.C = linearLayout3;
        this.D = linearLayout4;
        this.E = textView;
        this.F = textView2;
        this.G = linearLayout5;
        this.H = linearLayout6;
        this.I = textView3;
        this.J = textView4;
        this.K = textView5;
        this.L = textView6;
        this.M = facilityDetailTopView;
    }

    public static V4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static V4 E(LayoutInflater layoutInflater, Object obj) {
        return (V4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_detail, (ViewGroup) null, false, obj);
    }
}
