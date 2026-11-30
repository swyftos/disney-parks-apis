package com.disney.wdpro.mstemplate.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.mstemplate.R;
import com.disney.wdpro.mstemplate.view.TimelineFrameSelectView;
import com.meicam.sdk.NvsLiveWindow;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityCoverEditBinding implements ViewBinding {
    public final ConstraintLayout clLayoutBottomMenu;
    public final TimelineFrameSelectView frameSelectView;
    public final AppCompatImageView imgCenterGuideLine;
    public final IncludeBaseBottomTitleBinding includeTitle;
    public final NvsLiveWindow liveWindow;
    private final ConstraintLayout rootView;

    private ActivityCoverEditBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TimelineFrameSelectView timelineFrameSelectView, AppCompatImageView appCompatImageView, IncludeBaseBottomTitleBinding includeBaseBottomTitleBinding, NvsLiveWindow nvsLiveWindow) {
        this.rootView = constraintLayout;
        this.clLayoutBottomMenu = constraintLayout2;
        this.frameSelectView = timelineFrameSelectView;
        this.imgCenterGuideLine = appCompatImageView;
        this.includeTitle = includeBaseBottomTitleBinding;
        this.liveWindow = nvsLiveWindow;
    }

    public static ActivityCoverEditBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.cl_layout_bottom_menu;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.frame_select_view;
            TimelineFrameSelectView timelineFrameSelectView = (TimelineFrameSelectView) ViewBindings.findChildViewById(view, i);
            if (timelineFrameSelectView != null) {
                i = R.id.img_center_guide_line;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i);
                if (appCompatImageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.include_title))) != null) {
                    IncludeBaseBottomTitleBinding includeBaseBottomTitleBindingBind = IncludeBaseBottomTitleBinding.bind(viewFindChildViewById);
                    i = R.id.live_window;
                    NvsLiveWindow nvsLiveWindow = (NvsLiveWindow) ViewBindings.findChildViewById(view, i);
                    if (nvsLiveWindow != null) {
                        return new ActivityCoverEditBinding((ConstraintLayout) view, constraintLayout, timelineFrameSelectView, appCompatImageView, includeBaseBottomTitleBindingBind, nvsLiveWindow);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityCoverEditBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityCoverEditBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_cover_edit, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
