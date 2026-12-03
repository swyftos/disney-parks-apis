package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Barrier;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentEntryRequestConflictBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class T4 extends ViewDataBinding {
    public final LinearLayout A;
    public final View B;
    public final TextView C;
    public final TextView D;
    public final FacilityIconView E;
    public final TextView F;
    public final View G;
    public final OlcToolbar H;
    public final View I;
    public final Barrier w;
    public final TextView x;
    public final TextView y;
    public final BoldTimeTextView z;

    protected T4(Object obj, View view, int i, Barrier barrier, TextView textView, TextView textView2, BoldTimeTextView boldTimeTextView, LinearLayout linearLayout, View view2, TextView textView3, TextView textView4, FacilityIconView facilityIconView, TextView textView5, View view3, OlcToolbar olcToolbar, View view4) {
        super(obj, view, i);
        this.w = barrier;
        this.x = textView;
        this.y = textView2;
        this.z = boldTimeTextView;
        this.A = linearLayout;
        this.B = view2;
        this.C = textView3;
        this.D = textView4;
        this.E = facilityIconView;
        this.F = textView5;
        this.G = view3;
        this.H = olcToolbar;
        this.I = view4;
    }

    public static T4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static T4 E(LayoutInflater layoutInflater, Object obj) {
        return (T4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_conflict, (ViewGroup) null, false, obj);
    }
}
