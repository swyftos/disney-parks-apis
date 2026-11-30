package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d implements s9.a {
    public final FrameLayout fragmentContainer;
    public final e oppDineArrivalWindow;
    private final FrameLayout rootView;

    private d(FrameLayout frameLayout, FrameLayout frameLayout2, e eVar) {
        this.rootView = frameLayout;
        this.fragmentContainer = frameLayout2;
        this.oppDineArrivalWindow = eVar;
    }

    public static d a(View view) {
        View viewA;
        int i = rx.f.fragment_container;
        FrameLayout frameLayout = (FrameLayout) s9.b.a(view, i);
        if (frameLayout == null || (viewA = s9.b.a(view, (i = rx.f.opp_dine_arrival_window))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new d((FrameLayout) view, frameLayout, e.a(viewA));
    }

    public static d c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static d d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_activity_finder_details_fragment_container, viewGroup, false);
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
