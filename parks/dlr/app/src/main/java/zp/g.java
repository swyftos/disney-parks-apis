package zp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class g implements z9.a {
    public final b hybridLoadingLayout;
    public final FrameLayout hybridfragment;
    private final RelativeLayout rootView;

    private g(RelativeLayout relativeLayout, b bVar, FrameLayout frameLayout) {
        this.rootView = relativeLayout;
        this.hybridLoadingLayout = bVar;
        this.hybridfragment = frameLayout;
    }

    public static g a(View view) {
        int i = com.disney.wdpro.fnb.commons.f.hybrid_loading_layout;
        View viewA = z9.b.a(view, i);
        if (viewA != null) {
            b bVarA = b.a(viewA);
            int i2 = com.disney.wdpro.fnb.commons.f.hybridfragment;
            FrameLayout frameLayout = (FrameLayout) z9.b.a(view, i2);
            if (frameLayout != null) {
                return new g((RelativeLayout) view, bVarA, frameLayout);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static g c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static g d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(com.disney.wdpro.fnb.commons.g.fragment_fnb_hybrid, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
