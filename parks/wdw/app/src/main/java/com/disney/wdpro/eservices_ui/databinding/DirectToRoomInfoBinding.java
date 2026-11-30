package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class DirectToRoomInfoBinding implements a {
    public final FrameLayout dtrContainer;
    public final View endHubBar;
    public final ErrorViewBinding errorView;
    public final DirectToRoomHelperDetailsBinding helperDetails;
    public final View loadingIndicator;
    private final ConstraintLayout rootView;
    public final View startHubBar;
    public final DirectToRoomWelcomeMomentBinding welcomeMoment;

    private DirectToRoomInfoBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, View view, ErrorViewBinding errorViewBinding, DirectToRoomHelperDetailsBinding directToRoomHelperDetailsBinding, View view2, View view3, DirectToRoomWelcomeMomentBinding directToRoomWelcomeMomentBinding) {
        this.rootView = constraintLayout;
        this.dtrContainer = frameLayout;
        this.endHubBar = view;
        this.errorView = errorViewBinding;
        this.helperDetails = directToRoomHelperDetailsBinding;
        this.loadingIndicator = view2;
        this.startHubBar = view3;
        this.welcomeMoment = directToRoomWelcomeMomentBinding;
    }

    public static DirectToRoomInfoBinding bind(View view) {
        View viewA;
        View viewA2;
        View viewA3;
        View viewA4;
        int i = R.id.dtr_container;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null && (viewA = b.a(view, (i = R.id.endHubBar))) != null && (viewA2 = b.a(view, (i = R.id.error_view))) != null) {
            ErrorViewBinding errorViewBindingBind = ErrorViewBinding.bind(viewA2);
            i = R.id.helper_details;
            View viewA5 = b.a(view, i);
            if (viewA5 != null) {
                DirectToRoomHelperDetailsBinding directToRoomHelperDetailsBindingBind = DirectToRoomHelperDetailsBinding.bind(viewA5);
                i = R.id.loading_indicator;
                View viewA6 = b.a(view, i);
                if (viewA6 != null && (viewA3 = b.a(view, (i = R.id.startHubBar))) != null && (viewA4 = b.a(view, (i = R.id.welcome_moment))) != null) {
                    return new DirectToRoomInfoBinding((ConstraintLayout) view, frameLayout, viewA, errorViewBindingBind, directToRoomHelperDetailsBindingBind, viewA6, viewA3, DirectToRoomWelcomeMomentBinding.bind(viewA4));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DirectToRoomInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DirectToRoomInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.direct_to_room_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
