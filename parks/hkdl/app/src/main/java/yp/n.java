package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n implements s9.a {
    public final g loadingView;
    private final FrameLayout rootView;

    private n(FrameLayout frameLayout, g gVar) {
        this.rootView = frameLayout;
        this.loadingView = gVar;
    }

    public static n a(View view) {
        int i = op.d.loadingView;
        View viewA = s9.b.a(view, i);
        if (viewA == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new n((FrameLayout) view, g.a(viewA));
    }

    public static n c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static n d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.pre_check_in_loading_fragment, viewGroup, false);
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
