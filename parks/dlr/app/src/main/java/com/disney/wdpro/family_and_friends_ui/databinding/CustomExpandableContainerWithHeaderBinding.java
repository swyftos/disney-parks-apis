package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.ExpandableLayout;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class CustomExpandableContainerWithHeaderBinding implements a {
    public final ExpandableLayout expandableLayoutContainer;
    public final FrameLayout expandableVisibleHeader;
    private final LinearLayout rootView;

    private CustomExpandableContainerWithHeaderBinding(LinearLayout linearLayout, ExpandableLayout expandableLayout, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.expandableLayoutContainer = expandableLayout;
        this.expandableVisibleHeader = frameLayout;
    }

    public static CustomExpandableContainerWithHeaderBinding bind(View view) {
        int i = R.id.expandable_layout_container;
        ExpandableLayout expandableLayout = (ExpandableLayout) b.a(view, i);
        if (expandableLayout != null) {
            i = R.id.expandable_visible_header;
            FrameLayout frameLayout = (FrameLayout) b.a(view, i);
            if (frameLayout != null) {
                return new CustomExpandableContainerWithHeaderBinding((LinearLayout) view, expandableLayout, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CustomExpandableContainerWithHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CustomExpandableContainerWithHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.custom_expandable_container_with_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
