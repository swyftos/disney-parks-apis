package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: renamed from: x7.f5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentEntryRequestTimeSelectBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class AbstractC2004f5 extends ViewDataBinding {
    public final ConstraintLayout w;
    public final TextView x;
    public final RecyclerView y;
    public final OlcToolbar z;

    protected AbstractC2004f5(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = textView;
        this.y = recyclerView;
        this.z = olcToolbar;
    }

    public static AbstractC2004f5 D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static AbstractC2004f5 E(LayoutInflater layoutInflater, Object obj) {
        return (AbstractC2004f5) ViewDataBinding.q(layoutInflater, R$layout.fragment_entry_request_time_select, (ViewGroup) null, false, obj);
    }
}
