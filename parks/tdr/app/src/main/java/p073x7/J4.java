package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: FragmentContentTimeSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class J4 extends ViewDataBinding {
    public final TextView w;
    public final OlcToolbar x;
    public final RecyclerView y;

    protected J4(Object obj, View view, int i, TextView textView, OlcToolbar olcToolbar, RecyclerView recyclerView) {
        super(obj, view, i);
        this.w = textView;
        this.x = olcToolbar;
        this.y = recyclerView;
    }

    public static J4 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static J4 E(LayoutInflater layoutInflater, Object obj) {
        return (J4) ViewDataBinding.q(layoutInflater, R$layout.fragment_content_time_select, (ViewGroup) null, false, obj);
    }
}
