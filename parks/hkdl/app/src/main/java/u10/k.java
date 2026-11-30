package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class k implements s9.a {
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
        int i = k6.appBarLayout;
        AppBarLayout appBarLayoutA = s9.b.a(view, i);
        if (appBarLayoutA != null && (collapsingToolbarLayoutA = s9.b.a(view, (i = k6.collapsing_toolbar))) != null) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) view;
            i = k6.listvw;
            RecyclerView recyclerViewA = s9.b.a(view, i);
            if (recyclerViewA != null) {
                return new k(coordinatorLayout, appBarLayoutA, collapsingToolbarLayoutA, coordinatorLayout, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static k c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.fragment_home, viewGroup, false);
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
