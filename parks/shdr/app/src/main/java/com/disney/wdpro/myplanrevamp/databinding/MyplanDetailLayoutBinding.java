package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailBannerLayout;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailInfoCardLayout;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailListCardLayout;
import com.disney.wdpro.myplanrevamp.widget.MyPlanDetailOrderCardLayout;
import com.disney.wdpro.support.views.LoadFailedView;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MyplanDetailLayoutBinding implements ViewBinding {
    public final MyPlanDetailBannerLayout bannerLayout;
    public final MyPlanDetailListCardLayout facilityListLayout;
    public final MyPlanDetailInfoCardLayout infoCardLayout;
    public final LoadFailedView loadFailedLayout;
    public final NestedScrollView nestedScrollView;
    public final MyPlanDetailOrderCardLayout orderListLayout;
    public final PtrBaseContainer refreshLayout;
    private final FrameLayout rootView;
    public final DisneyTitleBarView titleBar;

    private MyplanDetailLayoutBinding(FrameLayout frameLayout, MyPlanDetailBannerLayout myPlanDetailBannerLayout, MyPlanDetailListCardLayout myPlanDetailListCardLayout, MyPlanDetailInfoCardLayout myPlanDetailInfoCardLayout, LoadFailedView loadFailedView, NestedScrollView nestedScrollView, MyPlanDetailOrderCardLayout myPlanDetailOrderCardLayout, PtrBaseContainer ptrBaseContainer, DisneyTitleBarView disneyTitleBarView) {
        this.rootView = frameLayout;
        this.bannerLayout = myPlanDetailBannerLayout;
        this.facilityListLayout = myPlanDetailListCardLayout;
        this.infoCardLayout = myPlanDetailInfoCardLayout;
        this.loadFailedLayout = loadFailedView;
        this.nestedScrollView = nestedScrollView;
        this.orderListLayout = myPlanDetailOrderCardLayout;
        this.refreshLayout = ptrBaseContainer;
        this.titleBar = disneyTitleBarView;
    }

    public static MyplanDetailLayoutBinding bind(View view) {
        int i = R.id.banner_layout;
        MyPlanDetailBannerLayout myPlanDetailBannerLayout = (MyPlanDetailBannerLayout) ViewBindings.findChildViewById(view, i);
        if (myPlanDetailBannerLayout != null) {
            i = R.id.facility_list_layout;
            MyPlanDetailListCardLayout myPlanDetailListCardLayout = (MyPlanDetailListCardLayout) ViewBindings.findChildViewById(view, i);
            if (myPlanDetailListCardLayout != null) {
                i = R.id.info_card_layout;
                MyPlanDetailInfoCardLayout myPlanDetailInfoCardLayout = (MyPlanDetailInfoCardLayout) ViewBindings.findChildViewById(view, i);
                if (myPlanDetailInfoCardLayout != null) {
                    i = R.id.load_failed_layout;
                    LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
                    if (loadFailedView != null) {
                        i = R.id.nested_scroll_view;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollView != null) {
                            i = R.id.order_list_layout;
                            MyPlanDetailOrderCardLayout myPlanDetailOrderCardLayout = (MyPlanDetailOrderCardLayout) ViewBindings.findChildViewById(view, i);
                            if (myPlanDetailOrderCardLayout != null) {
                                i = com.disney.wdpro.tangram_ui.R.id.refresh_layout;
                                PtrBaseContainer ptrBaseContainer = (PtrBaseContainer) ViewBindings.findChildViewById(view, i);
                                if (ptrBaseContainer != null) {
                                    i = R.id.title_bar;
                                    DisneyTitleBarView disneyTitleBarView = (DisneyTitleBarView) ViewBindings.findChildViewById(view, i);
                                    if (disneyTitleBarView != null) {
                                        return new MyplanDetailLayoutBinding((FrameLayout) view, myPlanDetailBannerLayout, myPlanDetailListCardLayout, myPlanDetailInfoCardLayout, loadFailedView, nestedScrollView, myPlanDetailOrderCardLayout, ptrBaseContainer, disneyTitleBarView);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MyplanDetailLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MyplanDetailLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.myplan_detail_layout, viewGroup, false);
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
