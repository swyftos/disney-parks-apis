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

/* JADX INFO: renamed from: x7.b5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTicketConfirmBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC1968b5 extends ViewDataBinding {
    public final TextView A;
    public final OlcToolbar B;
    public final TextView C;
    public final View D;
    public final LinearLayout E;
    public final TextView w;
    public final Group x;
    public final View y;
    public final LinearLayout z;

    protected AbstractC1968b5(Object obj, View view, int i, TextView textView, Group group, View view2, LinearLayout linearLayout, TextView textView2, OlcToolbar olcToolbar, TextView textView3, View view3, LinearLayout linearLayout2) {
        super(obj, view, i);
        this.w = textView;
        this.x = group;
        this.y = view2;
        this.z = linearLayout;
        this.A = textView2;
        this.B = olcToolbar;
        this.C = textView3;
        this.D = view3;
        this.E = linearLayout2;
    }

    public static AbstractC1968b5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC1968b5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC1968b5) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_ticket_confirm, (ViewGroup) null, false, obj);
    }
}
