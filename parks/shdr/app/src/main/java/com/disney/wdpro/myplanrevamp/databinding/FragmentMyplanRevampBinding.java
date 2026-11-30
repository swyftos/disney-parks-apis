package com.disney.wdpro.myplanrevamp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.widget.NoPlanLayout;
import com.disney.wdpro.support.views.SlideRecyclerView;
import com.disney.wdpro.support.views.SlidingUpPanelLayout;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentMyplanRevampBinding implements ViewBinding {
    public final TextView cancelTv;
    public final TextView doneTv;
    public final TextView editTv;
    public final FrameLayout flBg;
    public final FragmentMyplanRevampLayoutContainerBinding layoutBg;
    public final LinearLayout layoutScroll;
    public final NoPlanLayout noPlanLayout;
    public final SlideRecyclerView recyclerView;
    public final PtrBaseContainer refreshLayout;
    private final FrameLayout rootView;
    public final TextView showAllTv;
    public final SlidingUpPanelLayout slidingLayout;
    public final ImageView switchMapIv;
    public final TextView tipsSubtitleTv;
    public final TextView tipsTitleTv;

    private FragmentMyplanRevampBinding(FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, FrameLayout frameLayout2, FragmentMyplanRevampLayoutContainerBinding fragmentMyplanRevampLayoutContainerBinding, LinearLayout linearLayout, NoPlanLayout noPlanLayout, SlideRecyclerView slideRecyclerView, PtrBaseContainer ptrBaseContainer, TextView textView4, SlidingUpPanelLayout slidingUpPanelLayout, ImageView imageView, TextView textView5, TextView textView6) {
        this.rootView = frameLayout;
        this.cancelTv = textView;
        this.doneTv = textView2;
        this.editTv = textView3;
        this.flBg = frameLayout2;
        this.layoutBg = fragmentMyplanRevampLayoutContainerBinding;
        this.layoutScroll = linearLayout;
        this.noPlanLayout = noPlanLayout;
        this.recyclerView = slideRecyclerView;
        this.refreshLayout = ptrBaseContainer;
        this.showAllTv = textView4;
        this.slidingLayout = slidingUpPanelLayout;
        this.switchMapIv = imageView;
        this.tipsSubtitleTv = textView5;
        this.tipsTitleTv = textView6;
    }

    public static FragmentMyplanRevampBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.cancel_tv;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.done_tv;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.edit_tv;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView3 != null) {
                    i = R.id.fl_bg;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                    if (frameLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.layout_bg))) != null) {
                        FragmentMyplanRevampLayoutContainerBinding fragmentMyplanRevampLayoutContainerBindingBind = FragmentMyplanRevampLayoutContainerBinding.bind(viewFindChildViewById);
                        i = R.id.layout_scroll;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.no_plan_layout;
                            NoPlanLayout noPlanLayout = (NoPlanLayout) ViewBindings.findChildViewById(view, i);
                            if (noPlanLayout != null) {
                                i = R.id.recyclerView;
                                SlideRecyclerView slideRecyclerView = (SlideRecyclerView) ViewBindings.findChildViewById(view, i);
                                if (slideRecyclerView != null) {
                                    i = R.id.refreshLayout;
                                    PtrBaseContainer ptrBaseContainer = (PtrBaseContainer) ViewBindings.findChildViewById(view, i);
                                    if (ptrBaseContainer != null) {
                                        i = R.id.show_all_tv;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.sliding_layout;
                                            SlidingUpPanelLayout slidingUpPanelLayout = (SlidingUpPanelLayout) ViewBindings.findChildViewById(view, i);
                                            if (slidingUpPanelLayout != null) {
                                                i = R.id.switch_map_iv;
                                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                                if (imageView != null) {
                                                    i = R.id.tips_subtitle_tv;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tips_title_tv;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView6 != null) {
                                                            return new FragmentMyplanRevampBinding((FrameLayout) view, textView, textView2, textView3, frameLayout, fragmentMyplanRevampLayoutContainerBindingBind, linearLayout, noPlanLayout, slideRecyclerView, ptrBaseContainer, textView4, slidingUpPanelLayout, imageView, textView5, textView6);
                                                        }
                                                    }
                                                }
                                            }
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

    public static FragmentMyplanRevampBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyplanRevampBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_myplan_revamp, viewGroup, false);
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
