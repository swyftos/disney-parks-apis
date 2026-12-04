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
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectView;

/* JADX INFO: compiled from: FragmentEntryRequestSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Z4 extends ViewDataBinding {
    public final SwipeRefreshLayout A;
    public final LinearLayout B;
    public final EntryRequestSelectView C;
    public final TextView D;
    public final OlcToolbar E;
    public final LinearLayout F;
    public final LinearLayout G;
    public final TextView H;
    public final LinearLayout w;
    public final LinearLayout x;
    public final TextView y;
    public final TextView z;

    protected Z4(Object obj, View view, int i, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, SwipeRefreshLayout swipeRefreshLayout, LinearLayout linearLayout3, EntryRequestSelectView entryRequestSelectView, TextView textView3, OlcToolbar olcToolbar, LinearLayout linearLayout4, LinearLayout linearLayout5, TextView textView4) {
        super(obj, view, i);
        this.w = linearLayout;
        this.x = linearLayout2;
        this.y = textView;
        this.z = textView2;
        this.A = swipeRefreshLayout;
        this.B = linearLayout3;
        this.C = entryRequestSelectView;
        this.D = textView3;
        this.E = olcToolbar;
        this.F = linearLayout4;
        this.G = linearLayout5;
        this.H = textView4;
    }

    public static Z4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static Z4 E(LayoutInflater layoutInflater, Object obj) {
        return (Z4) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_select, (ViewGroup) null, false, obj);
    }
}
