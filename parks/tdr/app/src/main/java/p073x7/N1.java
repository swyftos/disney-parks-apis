package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import jp.tokyodisneyresort.portalapp.R$layout;

/* JADX INFO: compiled from: CustomFastpassTicketViewBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class N1 extends ViewDataBinding {
    public final TextView A;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    protected N1(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i);
        this.w = textView;
        this.x = textView2;
        this.y = textView3;
        this.z = textView4;
        this.A = textView5;
    }

    public static N1 D(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        return E(layoutInflater, viewGroup, z, f.d());
    }

    @Deprecated
    public static N1 E(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        return (N1) ViewDataBinding.q(layoutInflater, R$layout.custom_fastpass_ticket_view, viewGroup, z, obj);
    }
}
