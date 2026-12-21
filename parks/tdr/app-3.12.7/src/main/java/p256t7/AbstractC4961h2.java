package p256t7;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: renamed from: t7.h2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CustomOnlineCheckInInformationListBinding.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class AbstractC4961h2 extends ViewDataBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RecyclerView f53456w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final SwipeRefreshLayout f53457x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final TextView f53458y;

    protected AbstractC4961h2(Object obj, View view, int i10, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView) {
        super(obj, view, i10);
        this.f53456w = recyclerView;
        this.f53457x = swipeRefreshLayout;
        this.f53458y = textView;
    }
}
