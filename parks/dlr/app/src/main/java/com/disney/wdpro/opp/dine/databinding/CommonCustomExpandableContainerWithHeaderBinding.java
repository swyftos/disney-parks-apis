package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.ui.widget.expandable.CommonExpandableLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class CommonCustomExpandableContainerWithHeaderBinding implements a {
    public final CommonExpandableLayout expandableLayoutContainer;
    public final FrameLayout expandableVisibleHeader;
    private final LinearLayout rootView;

    private CommonCustomExpandableContainerWithHeaderBinding(LinearLayout linearLayout, CommonExpandableLayout commonExpandableLayout, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.expandableLayoutContainer = commonExpandableLayout;
        this.expandableVisibleHeader = frameLayout;
    }

    public static CommonCustomExpandableContainerWithHeaderBinding bind(View view) {
        int i = R.id.expandable_layout_container;
        CommonExpandableLayout commonExpandableLayoutA = b.a(view, i);
        if (commonExpandableLayoutA != null) {
            i = R.id.expandable_visible_header;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                return new CommonCustomExpandableContainerWithHeaderBinding((LinearLayout) view, commonExpandableLayoutA, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommonCustomExpandableContainerWithHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommonCustomExpandableContainerWithHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.common_custom_expandable_container_with_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
