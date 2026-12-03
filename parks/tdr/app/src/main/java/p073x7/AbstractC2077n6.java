package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.n6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentPremierAccessTicketConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2077n6 extends ViewDataBinding {
    public final TextView A;
    public final TextView B;
    public final OlcToolbar C;
    public final View D;
    public final LinearLayout E;
    public final TextView F;
    public final Group w;
    public final View x;
    public final LinearLayout y;
    public final TextView z;

    protected AbstractC2077n6(Object obj, View view, int i, Group group, View view2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, OlcToolbar olcToolbar, View view3, LinearLayout linearLayout2, TextView textView4) {
        super(obj, view, i);
        this.w = group;
        this.x = view2;
        this.y = linearLayout;
        this.z = textView;
        this.A = textView2;
        this.B = textView3;
        this.C = olcToolbar;
        this.D = view3;
        this.E = linearLayout2;
        this.F = textView4;
    }

    public static AbstractC2077n6 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2077n6 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2077n6) ViewDataBinding.q(layoutInflater, R$layout.fragment_premier_access_ticket_confirm, (ViewGroup) null, false, obj);
    }
}
