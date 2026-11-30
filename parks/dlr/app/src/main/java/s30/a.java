package s30;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class a implements z9.a {
    public final MaterialButton addButton;
    public final RecyclerView configurationsRecyclerView;
    private final CoordinatorLayout rootView;

    private a(CoordinatorLayout coordinatorLayout, MaterialButton materialButton, RecyclerView recyclerView) {
        this.rootView = coordinatorLayout;
        this.addButton = materialButton;
        this.configurationsRecyclerView = recyclerView;
    }

    public static a a(View view) {
        RecyclerView recyclerViewA;
        int i = w6.addButton;
        MaterialButton materialButtonA = z9.b.a(view, i);
        if (materialButtonA == null || (recyclerViewA = z9.b.a(view, (i = w6.configurationsRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new a((CoordinatorLayout) view, materialButtonA, recyclerViewA);
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(y6.activity_debug_remote_configuration, viewGroup, false);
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
