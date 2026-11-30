package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.ticketsandpasses.ui.R;
import com.disney.wdpro.ticketsandpasses.ui.views.EntitlementViewPager;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludeTicketsAndPassesHeaderViewBinding implements a {
    public final FrameLayout pagerFrameLayout;
    private final LinearLayout rootView;
    public final EntitlementViewPager viewPager;
    public final View viewPagerOpacityLayer;

    private IncludeTicketsAndPassesHeaderViewBinding(LinearLayout linearLayout, FrameLayout frameLayout, EntitlementViewPager entitlementViewPager, View view) {
        this.rootView = linearLayout;
        this.pagerFrameLayout = frameLayout;
        this.viewPager = entitlementViewPager;
        this.viewPagerOpacityLayer = view;
    }

    public static IncludeTicketsAndPassesHeaderViewBinding bind(View view) {
        View viewA;
        int i = R.id.pagerFrameLayout;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.view_pager;
            EntitlementViewPager entitlementViewPager = (EntitlementViewPager) b.a(view, i);
            if (entitlementViewPager != null && (viewA = b.a(view, (i = R.id.view_pager_opacity_layer))) != null) {
                return new IncludeTicketsAndPassesHeaderViewBinding((LinearLayout) view, frameLayout, entitlementViewPager, viewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludeTicketsAndPassesHeaderViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludeTicketsAndPassesHeaderViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_tickets_and_passes_header_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
