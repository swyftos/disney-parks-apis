package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e implements s9.a {
    private final ConstraintLayout rootView;
    public final k waitTimeCtaContainer;
    public final RecyclerView waitTimeRecyclerview;

    private e(ConstraintLayout constraintLayout, k kVar, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.waitTimeCtaContainer = kVar;
        this.waitTimeRecyclerview = recyclerView;
    }

    public static e a(View view) {
        int i = op.d.waitTimeCtaContainer;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            k kVarA = k.a(viewA);
            int i2 = op.d.waitTimeRecyclerview;
            RecyclerView recyclerViewA = s9.b.a(view, i2);
            if (recyclerViewA != null) {
                return new e((ConstraintLayout) view, kVarA, recyclerViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static e c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static e d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.dine_check_in_fragment_wait_time_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
