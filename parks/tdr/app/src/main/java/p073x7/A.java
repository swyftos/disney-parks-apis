package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityFilterBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class A extends ViewDataBinding {
    public final ConstraintLayout w;
    public final RecyclerView x;
    public final Button y;
    public final OlcToolbar z;

    protected A(Object obj, View view, int i, ConstraintLayout constraintLayout, RecyclerView recyclerView, Button button, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = recyclerView;
        this.y = button;
        this.z = olcToolbar;
    }

    public static A D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static A E(LayoutInflater layoutInflater, Object obj) {
        return (A) ViewDataBinding.q(layoutInflater, R$layout.activity_filter, (ViewGroup) null, false, obj);
    }
}
