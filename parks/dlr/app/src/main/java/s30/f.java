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
public final class f implements z9.a {
    public final AppBarLayout appBarLayout;
    public final CollapsingToolbarLayout collapsingToolbar;
    public final RecyclerView moreScreenRecyclerView;
    public final CoordinatorLayout parentMoreContainer;
    public final r profileHeader;
    private final CoordinatorLayout rootView;

    private f(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, CoordinatorLayout coordinatorLayout2, r rVar) {
        this.rootView = coordinatorLayout;
        this.appBarLayout = appBarLayout;
        this.collapsingToolbar = collapsingToolbarLayout;
        this.moreScreenRecyclerView = recyclerView;
        this.parentMoreContainer = coordinatorLayout2;
        this.profileHeader = rVar;
    }

    public static f a(View view) {
        CollapsingToolbarLayout collapsingToolbarLayoutA;
        RecyclerView recyclerViewA;
        int i = w6.appBarLayout;
        AppBarLayout appBarLayoutA = z9.b.a(view, i);
        if (appBarLayoutA != null && (collapsingToolbarLayoutA = z9.b.a(view, (i = w6.collapsingToolbar))) != null && (recyclerViewA = z9.b.a(view, (i = w6.moreScreenRecyclerView))) != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = w6.profileHeader;
            View viewA = z9.b.a(view, i);
            if (viewA != null) {
                return new f(coordinatorLayout, appBarLayoutA, collapsingToolbarLayoutA, recyclerViewA, coordinatorLayout, r.a(viewA));
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static f c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.fragment_baymax_more, viewGroup, false);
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
