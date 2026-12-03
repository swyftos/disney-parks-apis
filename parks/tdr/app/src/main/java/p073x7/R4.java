package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestVideoFrameLayout;

/* JADX INFO: compiled from: FragmentEntryRequestConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class R4 extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final TextView D;
    public final TextView E;
    public final Group F;
    public final TextView G;
    public final ImageView H;
    public final TextView I;
    public final TextView J;
    public final TextView K;
    public final TextView L;
    public final EntryRequestVideoFrameLayout M;
    public final TextView N;
    public final TextView O;
    public final TextView P;
    public final TextView Q;
    public final TextView R;
    public final TextView S;
    public final TextView T;
    public final TextView U;
    public final TextView V;
    public final TextView W;
    public final FacilityIconView X;
    public final Group Y;
    public final TextView Z;
    public final LinearLayoutCompat a0;
    public final TextView b0;
    public final TextView c0;
    public final OlcToolbar d0;
    public final LinearLayout e0;
    public final TextView f0;
    public final View g0;
    public final View h0;
    public final View i0;
    public final View j0;
    public final View k0;
    public final View l0;
    public final View m0;
    public final TextView w;
    public final TextView x;
    public final Group y;
    public final ConstraintLayout z;

    protected R4(Object obj, View view, int i, TextView textView, TextView textView2, Group group, ConstraintLayout constraintLayout, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, Group group2, TextView textView8, ImageView imageView, TextView textView9, TextView textView10, TextView textView11, TextView textView12, EntryRequestVideoFrameLayout entryRequestVideoFrameLayout, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, FacilityIconView facilityIconView, Group group3, TextView textView23, LinearLayoutCompat linearLayoutCompat, TextView textView24, TextView textView25, OlcToolbar olcToolbar, LinearLayout linearLayout, TextView textView26, View view2, View view3, View view4, View view5, View view6, View view7, View view8) {
        super(obj, view, i);
        this.w = textView;
        this.x = textView2;
        this.y = group;
        this.z = constraintLayout;
        this.A = textView3;
        this.B = textView4;
        this.C = textView5;
        this.D = textView6;
        this.E = textView7;
        this.F = group2;
        this.G = textView8;
        this.H = imageView;
        this.I = textView9;
        this.J = textView10;
        this.K = textView11;
        this.L = textView12;
        this.M = entryRequestVideoFrameLayout;
        this.N = textView13;
        this.O = textView14;
        this.P = textView15;
        this.Q = textView16;
        this.R = textView17;
        this.S = textView18;
        this.T = textView19;
        this.U = textView20;
        this.V = textView21;
        this.W = textView22;
        this.X = facilityIconView;
        this.Y = group3;
        this.Z = textView23;
        this.a0 = linearLayoutCompat;
        this.b0 = textView24;
        this.c0 = textView25;
        this.d0 = olcToolbar;
        this.e0 = linearLayout;
        this.f0 = textView26;
        this.g0 = view2;
        this.h0 = view3;
        this.i0 = view4;
        this.j0 = view5;
        this.k0 = view6;
        this.l0 = view7;
        this.m0 = view8;
    }

    public static R4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static R4 E(LayoutInflater layoutInflater, Object obj) {
        return (R4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_confirm, (ViewGroup) null, false, obj);
    }
}
