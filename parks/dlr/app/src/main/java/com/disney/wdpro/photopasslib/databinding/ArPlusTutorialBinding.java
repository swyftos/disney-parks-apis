package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ar_plus.tutorial.presentation.ui.BubbleDialog;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArPlusTutorialBinding implements a {
    public final BubbleDialog arBubbleCamera;
    public final BubbleDialog arBubbleExplore;
    public final BubbleDialog arBubbleHelp;
    public final BubbleDialog arBubbleLenses;
    public final ConstraintLayout arClMaincontainerContainer;
    public final ImageView arPlusImage;
    public final AppCompatButton btnCloseTour;
    public final TutorialBubbleContainerBinding dialogBar;
    public final TutorialDotsSelectedBinding dotsContainer;
    public final Guideline guideline2;
    public final Guideline guideline4;
    public final ImageView imageView;
    private final ConstraintLayout rootView;
    public final GlueTextView tvArBody;

    private ArPlusTutorialBinding(ConstraintLayout constraintLayout, BubbleDialog bubbleDialog, BubbleDialog bubbleDialog2, BubbleDialog bubbleDialog3, BubbleDialog bubbleDialog4, ConstraintLayout constraintLayout2, ImageView imageView, AppCompatButton appCompatButton, TutorialBubbleContainerBinding tutorialBubbleContainerBinding, TutorialDotsSelectedBinding tutorialDotsSelectedBinding, Guideline guideline, Guideline guideline2, ImageView imageView2, GlueTextView glueTextView) {
        this.rootView = constraintLayout;
        this.arBubbleCamera = bubbleDialog;
        this.arBubbleExplore = bubbleDialog2;
        this.arBubbleHelp = bubbleDialog3;
        this.arBubbleLenses = bubbleDialog4;
        this.arClMaincontainerContainer = constraintLayout2;
        this.arPlusImage = imageView;
        this.btnCloseTour = appCompatButton;
        this.dialogBar = tutorialBubbleContainerBinding;
        this.dotsContainer = tutorialDotsSelectedBinding;
        this.guideline2 = guideline;
        this.guideline4 = guideline2;
        this.imageView = imageView2;
        this.tvArBody = glueTextView;
    }

    public static ArPlusTutorialBinding bind(View view) {
        AppCompatButton appCompatButtonA;
        View viewA;
        Guideline guidelineA;
        GlueTextView glueTextViewA;
        int i = R.id.ar_bubble_camera;
        BubbleDialog bubbleDialog = (BubbleDialog) b.a(view, i);
        if (bubbleDialog != null) {
            i = R.id.ar_bubble_explore;
            BubbleDialog bubbleDialog2 = (BubbleDialog) b.a(view, i);
            if (bubbleDialog2 != null) {
                i = R.id.ar_bubble_help;
                BubbleDialog bubbleDialog3 = (BubbleDialog) b.a(view, i);
                if (bubbleDialog3 != null) {
                    i = R.id.ar_bubble_lenses;
                    BubbleDialog bubbleDialog4 = (BubbleDialog) b.a(view, i);
                    if (bubbleDialog4 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) view;
                        i = R.id.ar_plus_image;
                        ImageView imageView = (ImageView) b.a(view, i);
                        if (imageView != null && (appCompatButtonA = b.a(view, (i = R.id.btn_close_tour))) != null && (viewA = b.a(view, (i = R.id.dialog_bar))) != null) {
                            TutorialBubbleContainerBinding tutorialBubbleContainerBindingBind = TutorialBubbleContainerBinding.bind(viewA);
                            i = R.id.dots_container;
                            View viewA2 = b.a(view, i);
                            if (viewA2 != null) {
                                TutorialDotsSelectedBinding tutorialDotsSelectedBindingBind = TutorialDotsSelectedBinding.bind(viewA2);
                                i = R.id.guideline2;
                                Guideline guidelineA2 = b.a(view, i);
                                if (guidelineA2 != null && (guidelineA = b.a(view, (i = R.id.guideline4))) != null) {
                                    i = R.id.imageView;
                                    ImageView imageView2 = (ImageView) b.a(view, i);
                                    if (imageView2 != null && (glueTextViewA = b.a(view, (i = R.id.tv_ar_body))) != null) {
                                        return new ArPlusTutorialBinding(constraintLayout, bubbleDialog, bubbleDialog2, bubbleDialog3, bubbleDialog4, constraintLayout, imageView, appCompatButtonA, tutorialBubbleContainerBindingBind, tutorialDotsSelectedBindingBind, guidelineA2, guidelineA, imageView2, glueTextViewA);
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

    public static ArPlusTutorialBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArPlusTutorialBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ar_plus_tutorial, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
