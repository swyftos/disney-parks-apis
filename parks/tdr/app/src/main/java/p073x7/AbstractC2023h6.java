package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectAreaBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2023h6 extends ViewDataBinding {
    public final TextView A;
    public final RecyclerView B;
    public final TextView C;
    public final TextView D;
    public final View E;
    public final OlcToolbar F;
    public final ImageView w;
    public final FacilityIconView x;
    public final ConstraintLayout y;
    public final TextView z;

    protected AbstractC2023h6(Object obj, View view, int i, ImageView imageView, FacilityIconView facilityIconView, ConstraintLayout constraintLayout, TextView textView, TextView textView2, RecyclerView recyclerView, TextView textView3, TextView textView4, View view2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = imageView;
        this.x = facilityIconView;
        this.y = constraintLayout;
        this.z = textView;
        this.A = textView2;
        this.B = recyclerView;
        this.C = textView3;
        this.D = textView4;
        this.E = view2;
        this.F = olcToolbar;
    }

    public static AbstractC2023h6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2023h6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2023h6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_select_area, (ViewGroup) null, false, obj);
    }
}
