package p256t7;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityNewsListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Z extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f53079A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f53080w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f53081x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f53082y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SwipeRefreshLayout f53083z;

    protected Z(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f53080w = constraintLayout;
        this.f53081x = textView;
        this.f53082y = recyclerView;
        this.f53083z = swipeRefreshLayout;
        this.f53079A = olcToolbar;
    }

    public static Z D(LayoutInflater layoutInflater) {
        return E(layoutInflater, f.d());
    }

    @Deprecated
    public static Z E(LayoutInflater layoutInflater, Object obj) {
        return (Z) ViewDataBinding.q(layoutInflater, R$layout.activity_news_list, null, false, obj);
    }
}
