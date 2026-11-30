package com.disney.wdpro.park.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.widget.SnowballHeader;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivityMiniProgramInteractionContainerBinding implements ViewBinding {
    public final Button interactionButton;
    public final View interactionDividerView;
    public final ImageView interactionImageView;
    public final RelativeLayout interactionJumpLayout;
    public final View panelGoBackTouch;
    public final NestedScrollView productionScrollView;
    private final RelativeLayout rootView;
    public final SnowballHeader snowballHeader;
    public final TextView termTextView;

    private ActivityMiniProgramInteractionContainerBinding(RelativeLayout relativeLayout, Button button, View view, ImageView imageView, RelativeLayout relativeLayout2, View view2, NestedScrollView nestedScrollView, SnowballHeader snowballHeader, TextView textView) {
        this.rootView = relativeLayout;
        this.interactionButton = button;
        this.interactionDividerView = view;
        this.interactionImageView = imageView;
        this.interactionJumpLayout = relativeLayout2;
        this.panelGoBackTouch = view2;
        this.productionScrollView = nestedScrollView;
        this.snowballHeader = snowballHeader;
        this.termTextView = textView;
    }

    public static ActivityMiniProgramInteractionContainerBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.interactionButton;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.interactionDividerView))) != null) {
            i = R.id.interactionImageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.interactionJumpLayout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.panel_go_back_touch))) != null) {
                    i = R.id.productionScrollView;
                    NestedScrollView nestedScrollView = (NestedScrollView) ViewBindings.findChildViewById(view, i);
                    if (nestedScrollView != null) {
                        i = R.id.snowball_header;
                        SnowballHeader snowballHeader = (SnowballHeader) ViewBindings.findChildViewById(view, i);
                        if (snowballHeader != null) {
                            i = R.id.termTextView;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                return new ActivityMiniProgramInteractionContainerBinding((RelativeLayout) view, button, viewFindChildViewById, imageView, relativeLayout, viewFindChildViewById2, nestedScrollView, snowballHeader, textView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ActivityMiniProgramInteractionContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityMiniProgramInteractionContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_mini_program_interaction_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
