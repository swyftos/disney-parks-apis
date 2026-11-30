package u10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import w00.k6;
import w00.m6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class a implements s9.a {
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
        int i = k6.addButton;
        MaterialButton materialButtonA = s9.b.a(view, i);
        if (materialButtonA == null || (recyclerViewA = s9.b.a(view, (i = k6.configurationsRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new a((CoordinatorLayout) view, materialButtonA, recyclerViewA);
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(m6.activity_debug_remote_configuration, viewGroup, false);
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
