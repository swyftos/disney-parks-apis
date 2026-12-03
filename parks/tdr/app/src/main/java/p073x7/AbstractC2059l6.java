package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.l6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessSelectDurationBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2059l6 extends ViewDataBinding {
    public final View A;
    public final OlcToolbar B;
    public final FacilityIconView w;
    public final TextView x;
    public final TextView y;
    public final RecyclerView z;

    protected AbstractC2059l6(Object obj, View view, int i, FacilityIconView facilityIconView, TextView textView, TextView textView2, RecyclerView recyclerView, View view2, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = facilityIconView;
        this.x = textView;
        this.y = textView2;
        this.z = recyclerView;
        this.A = view2;
        this.B = olcToolbar;
    }

    public static AbstractC2059l6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2059l6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2059l6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_select_duration, (ViewGroup) null, false, obj);
    }
}
