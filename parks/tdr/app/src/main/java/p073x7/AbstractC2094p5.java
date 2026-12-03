package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;

/* JADX INFO: renamed from: x7.p5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentFacilitySelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2094p5 extends ViewDataBinding {
    public final SwipeRefreshLayout A;
    public final ContentFacilityView B;
    public final TextView C;
    public final LinearLayout D;
    public final OlcToolbar E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final TextView H;
    public final LinearLayout w;
    public final LinearLayout x;
    public final TextView y;
    public final TextView z;

    protected AbstractC2094p5(Object obj, View view, int i, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, SwipeRefreshLayout swipeRefreshLayout, ContentFacilityView contentFacilityView, TextView textView3, LinearLayout linearLayout3, OlcToolbar olcToolbar, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView4) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = linearLayout2;
        this.y = textView;
        this.z = textView2;
        this.A = swipeRefreshLayout;
        this.B = contentFacilityView;
        this.C = textView3;
        this.D = linearLayout3;
        this.E = olcToolbar;
        this.F = linearLayout4;
        this.G = linearLayout5;
        this.H = textView4;
    }

    public static AbstractC2094p5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2094p5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2094p5) ViewDataBinding.q(layoutInflater, R$layout.fragment_facility_select, (ViewGroup) null, false, obj);
    }
}
