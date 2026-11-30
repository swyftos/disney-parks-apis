package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.DisneyTitleBarView;
import com.disney.wdpro.support.views.LoadFailedView;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class HistoryPlanDetailLayoutBinding implements ViewBinding {
    public final ImageView emptyDefaultIv;
    public final MaterialTextView emptyDefaultTv;
    public final RecyclerView listRv;
    public final LoadFailedView loadFailedLayout;
    public final NestedScrollView nestedScrollView;
    public final LinearLayout noItemLl;
    public final MaterialTextView planDateTv;
    public final MaterialTextView planDescTv;
    private final FrameLayout rootView;
    public final DisneyTitleBarView titleBar;

    private HistoryPlanDetailLayoutBinding(FrameLayout frameLayout, ImageView imageView, MaterialTextView materialTextView, RecyclerView recyclerView, LoadFailedView loadFailedView, NestedScrollView nestedScrollView, LinearLayout linearLayout, MaterialTextView materialTextView2, MaterialTextView materialTextView3, DisneyTitleBarView disneyTitleBarView) {
        this.rootView = frameLayout;
        this.emptyDefaultIv = imageView;
        this.emptyDefaultTv = materialTextView;
        this.listRv = recyclerView;
        this.loadFailedLayout = loadFailedView;
        this.nestedScrollView = nestedScrollView;
        this.noItemLl = linearLayout;
        this.planDateTv = materialTextView2;
        this.planDescTv = materialTextView3;
        this.titleBar = disneyTitleBarView;
    }

    public static HistoryPlanDetailLayoutBinding bind(View view) {
        int i = R.id.empty_default_iv;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.empty_default_tv;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.list_rv;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.load_failed_layout;
                    LoadFailedView loadFailedView = (LoadFailedView) ViewBindings.findChildViewById(view, i);
                    if (loadFailedView != null) {
                        i = R.id.nestedScrollView;
                        NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                        if (nestedScrollView != null) {
                            i = R.id.no_item_ll;
                            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout != null) {
                                i = R.id.plan_date_tv;
                                MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                if (materialTextView2 != null) {
                                    i = R.id.plan_desc_tv;
                                    MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                                    if (materialTextView3 != null) {
                                        i = R.id.title_bar;
                                        DisneyTitleBarView disneyTitleBarView = (DisneyTitleBarView) ViewBindings.findChildViewById(view, i);
                                        if (disneyTitleBarView != null) {
                                            return new HistoryPlanDetailLayoutBinding((FrameLayout) view, imageView, materialTextView, recyclerView, loadFailedView, nestedScrollView, linearLayout, materialTextView2, materialTextView3, disneyTitleBarView);
                                        }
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

    public static HistoryPlanDetailLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static HistoryPlanDetailLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.history_plan_detail_layout, viewGroup, false);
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
