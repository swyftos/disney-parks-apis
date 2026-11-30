package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.widget.ProgressWheel;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements s9.a {
    private final FrameLayout rootView;
    public final ProgressWheel walkUpListProgressWheel;
    public final RecyclerView walkUpListRecyclerView;

    private f(FrameLayout frameLayout, ProgressWheel progressWheel, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.walkUpListProgressWheel = progressWheel;
        this.walkUpListRecyclerView = recyclerView;
    }

    public static f a(View view) {
        RecyclerView recyclerViewA;
        int i = op.d.walkUpListProgressWheel;
        ProgressWheel progressWheelA = s9.b.a(view, i);
        if (progressWheelA == null || (recyclerViewA = s9.b.a(view, (i = op.d.walkUpListRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new f((FrameLayout) view, progressWheelA, recyclerViewA);
    }

    public static f c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static f d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.dine_check_in_fragment_walk_up_list_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
