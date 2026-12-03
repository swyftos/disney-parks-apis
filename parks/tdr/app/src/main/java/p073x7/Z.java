package p073x7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityNewsListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class Z extends ViewDataBinding {
    public final OlcToolbar A;
    public final ConstraintLayout w;
    public final TextView x;
    public final RecyclerView y;
    public final SwipeRefreshLayout z;

    protected Z(Object obj, View view, int i, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, OlcToolbar olcToolbar) {
        super(obj, view, i);
        this.w = constraintLayout;
        this.x = textView;
        this.y = recyclerView;
        this.z = swipeRefreshLayout;
        this.A = olcToolbar;
    }

    public static Z D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static Z E(LayoutInflater layoutInflater, Object obj) {
        return (Z) ViewDataBinding.q(layoutInflater, R$layout.activity_news_list, (ViewGroup) null, false, obj);
    }
}
