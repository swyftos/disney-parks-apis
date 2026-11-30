package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements z9.a {
    public final AppBarLayout appBarLayout;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final CoordinatorLayout coordinator;
    public final RecyclerView listvw;
    private final CoordinatorLayout rootView;

    private k(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, CoordinatorLayout coordinatorLayout2, RecyclerView recyclerView) {
        this.rootView = coordinatorLayout;
        this.appBarLayout = appBarLayout;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.coordinator = coordinatorLayout2;
        this.listvw = recyclerView;
    }

    public static k a(View view) {
        CollapsingToolbarLayout collapsingToolbarLayoutA;
        int i = w6.appBarLayout;
        AppBarLayout appBarLayoutA = z9.b.a(view, i);
        if (appBarLayoutA != null && (collapsingToolbarLayoutA = z9.b.a(view, (i = w6.collapsing_toolbar))) != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = w6.listvw;
            RecyclerView recyclerViewA = z9.b.a(view, i);
            if (recyclerViewA != null) {
                return new k(coordinatorLayout, appBarLayoutA, collapsingToolbarLayoutA, coordinatorLayout, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_home, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.rootView;
    }
}
