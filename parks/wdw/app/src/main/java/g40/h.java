package g40;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.x6;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes22.dex */
public final class h implements z9.a {
    public final FloatingActionButton addHeaderFab;
    public final RecyclerView headersRecyclerView;
    private final CoordinatorLayout rootView;

    private h(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, RecyclerView recyclerView) {
        this.rootView = coordinatorLayout;
        this.addHeaderFab = floatingActionButton;
        this.headersRecyclerView = recyclerView;
    }

    public static h a(View view) {
        RecyclerView recyclerViewA;
        int i = v6.addHeaderFab;
        FloatingActionButton floatingActionButtonA = z9.b.a(view, i);
        if (floatingActionButtonA == null || (recyclerViewA = z9.b.a(view, (i = v6.headersRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new h((CoordinatorLayout) view, floatingActionButtonA, recyclerViewA);
    }

    public static h c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(x6.fragment_custom_headers, viewGroup, false);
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
