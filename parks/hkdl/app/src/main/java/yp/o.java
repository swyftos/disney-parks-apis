package yp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o implements s9.a {
    public final FrameLayout containerLocationServicesDisabled;
    public final h containerView;
    private final FrameLayout rootView;

    private o(FrameLayout frameLayout, FrameLayout frameLayout2, h hVar) {
        this.rootView = frameLayout;
        this.containerLocationServicesDisabled = frameLayout2;
        this.containerView = hVar;
    }

    public static o a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = op.d.containerView;
        View viewA = s9.b.a(view, i);
        if (viewA != null) {
            return new o(frameLayout, frameLayout, h.a(viewA));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static o c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static o d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(op.e.pre_check_in_location_services_fragment, viewGroup, false);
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
