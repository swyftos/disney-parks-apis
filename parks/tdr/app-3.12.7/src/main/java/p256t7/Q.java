package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;

/* JADX INFO: compiled from: ActivityMessageListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class Q extends ViewDataBinding {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final OlcToolbar f52710A;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ConstraintLayout f52711w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f52712x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RecyclerView f52713y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SwipeRefreshLayout f52714z;

    protected Q(Object obj, View view, int i10, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, OlcToolbar olcToolbar) {
        super(obj, view, i10);
        this.f52711w = constraintLayout;
        this.f52712x = textView;
        this.f52713y = recyclerView;
        this.f52714z = swipeRefreshLayout;
        this.f52710A = olcToolbar;
    }
}
