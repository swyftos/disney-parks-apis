package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.widget.CoordinatedScrollView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public final class DashboardSlidingBodyBinding implements ViewBinding {
    public final FrameLayout containerSlidingBody;
    public final View dashboardScrollShadow;
    public final CoordinatedScrollView dashboardScrollView;
    public final FrameLayout fragmentDashboard;
    public final View imgAvatarMock;
    private final FrameLayout rootView;
    public final LinearLayout scrollViewContentContainer;

    private DashboardSlidingBodyBinding(FrameLayout frameLayout, FrameLayout frameLayout2, View view, CoordinatedScrollView coordinatedScrollView, FrameLayout frameLayout3, View view2, LinearLayout linearLayout) {
        this.rootView = frameLayout;
        this.containerSlidingBody = frameLayout2;
        this.dashboardScrollShadow = view;
        this.dashboardScrollView = coordinatedScrollView;
        this.fragmentDashboard = frameLayout3;
        this.imgAvatarMock = view2;
        this.scrollViewContentContainer = linearLayout;
    }

    public static DashboardSlidingBodyBinding bind(View view) {
        View viewFindChildViewById;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.dashboard_scroll_shadow;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            i = R.id.dashboard_scroll_view;
            CoordinatedScrollView coordinatedScrollView = (CoordinatedScrollView) ViewBindings.findChildViewById(view, i);
            if (coordinatedScrollView != null) {
                i = R.id.fragment_dashboard;
                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.img_avatar_mock))) != null) {
                    i = R.id.scroll_view_content_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        return new DashboardSlidingBodyBinding(frameLayout, frameLayout, viewFindChildViewById2, coordinatedScrollView, frameLayout2, viewFindChildViewById, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DashboardSlidingBodyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DashboardSlidingBodyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dashboard_sliding_body, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
