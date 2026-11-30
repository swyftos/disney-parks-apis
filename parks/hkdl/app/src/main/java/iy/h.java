package iy;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.common.view.OppErrorView;
import com.disney.wdpro.support.widget.Loader;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class h implements s9.a {
    public final OppErrorView oppDineErrorMessageView;
    public final Loader oppLoader;
    public final RecyclerView oppRecyclerView;
    private final FrameLayout rootView;

    private h(FrameLayout frameLayout, OppErrorView oppErrorView, Loader loader, RecyclerView recyclerView) {
        this.rootView = frameLayout;
        this.oppDineErrorMessageView = oppErrorView;
        this.oppLoader = loader;
        this.oppRecyclerView = recyclerView;
    }

    public static h a(View view) {
        Loader loaderA;
        RecyclerView recyclerViewA;
        int i = rx.f.opp_dine_error_message_view;
        OppErrorView oppErrorView = (OppErrorView) s9.b.a(view, i);
        if (oppErrorView == null || (loaderA = s9.b.a(view, (i = rx.f.opp_loader))) == null || (recyclerViewA = s9.b.a(view, (i = rx.f.opp_recycler_view))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new h((FrameLayout) view, oppErrorView, loaderA, recyclerViewA);
    }

    public static h c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static h d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(rx.h.opp_dine_my_orders_fragment, viewGroup, false);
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
