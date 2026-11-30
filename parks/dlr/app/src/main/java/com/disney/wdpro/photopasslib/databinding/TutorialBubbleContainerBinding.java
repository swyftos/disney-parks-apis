package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class TutorialBubbleContainerBinding implements a {
    public final ConstraintLayout clBubbleBarContainer;
    public final ConstraintLayout clBubbleMainContainer;
    public final ImageView ivTutorialBarNextroundbutton;
    public final ImageView ivTutorialFlash;
    public final ImageView ivTutorialGrid;
    public final ImageView ivTutorialSwitch;
    private final ConstraintLayout rootView;
    public final ImageView trangleUp;
    public final GlueTextView tvBubbleToggleText;
    public final GlueTextView tvTutorialGrid;
    public final GlueTextView tvTutorialSwitch;

    private TutorialBubbleContainerBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, GlueTextView glueTextView, GlueTextView glueTextView2, GlueTextView glueTextView3) {
        this.rootView = constraintLayout;
        this.clBubbleBarContainer = constraintLayout2;
        this.clBubbleMainContainer = constraintLayout3;
        this.ivTutorialBarNextroundbutton = imageView;
        this.ivTutorialFlash = imageView2;
        this.ivTutorialGrid = imageView3;
        this.ivTutorialSwitch = imageView4;
        this.trangleUp = imageView5;
        this.tvBubbleToggleText = glueTextView;
        this.tvTutorialGrid = glueTextView2;
        this.tvTutorialSwitch = glueTextView3;
    }

    public static TutorialBubbleContainerBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        GlueTextView glueTextViewA3;
        int i = R.id.cl_bubble_bar_container;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.iv_tutorial_bar_nextroundbutton;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.iv_tutorial_flash;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null) {
                    i = R.id.iv_tutorial_grid;
                    ImageView imageView3 = (ImageView) b.a(view, i);
                    if (imageView3 != null) {
                        i = R.id.iv_tutorial_switch;
                        ImageView imageView4 = (ImageView) b.a(view, i);
                        if (imageView4 != null) {
                            i = R.id.trangle_up;
                            ImageView imageView5 = (ImageView) b.a(view, i);
                            if (imageView5 != null && (glueTextViewA = b.a(view, (i = R.id.tv_bubble_toggle_text))) != null && (glueTextViewA2 = b.a(view, (i = R.id.tv_tutorial_grid))) != null && (glueTextViewA3 = b.a(view, (i = R.id.tv_tutorial_switch))) != null) {
                                return new TutorialBubbleContainerBinding(constraintLayout, constraintLayoutA, constraintLayout, imageView, imageView2, imageView3, imageView4, imageView5, glueTextViewA, glueTextViewA2, glueTextViewA3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TutorialBubbleContainerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static TutorialBubbleContainerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.tutorial_bubble_container, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
