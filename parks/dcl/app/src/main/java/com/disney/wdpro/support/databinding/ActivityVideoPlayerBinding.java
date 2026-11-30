package com.disney.wdpro.support.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.R$id;
import com.disney.wdpro.support.R$layout;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.video.VideoDisneyView;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityVideoPlayerBinding implements ViewBinding {
    public final ConstraintLayout buttonsWrapper;
    public final TextView closeVideoButton;
    public final TextView closedCaptionButton;
    public final TextView closedCaptionLandscapeButton;
    public final ConstraintLayout ctasLandscapeWrapper;
    public final ConstraintLayout ctasWrapper;
    public final Barrier ctasWrapperBarrier;
    public final ConstraintLayout errorAndLoadingBackground;
    public final ConstraintLayout flexSpace;
    public final View gradientVw;
    public final TextView iconLeftBackward;
    public final TextView iconRightForward;
    public final TextView iconVideoBackward;
    public final TextView iconVideoForward;
    public final LottieAnimationView imageView;
    public final AppCompatImageView leftBackwardBackground;
    public final ConstraintLayout leftTap;
    public final Loader loadingProgress;
    public final ConstraintLayout mediaContentWrapper;
    public final ConstraintLayout mediaPlayerWrapper;
    public final View minCtaWrapperHeightView;
    public final AppCompatImageView rightForwardBackground;
    public final ConstraintLayout rightTap;
    private final ConstraintLayout rootView;
    public final ConstraintLayout tapWrapper;
    public final ConstraintLayout uiContainer;
    public final ConstraintLayout videoCtasWrapper;
    public final HyperionButton videoDetailLandscapePrimaryButton;
    public final HyperionButton videoDetailLandscapeSecondaryButton;
    public final HyperionButton videoDetailPrimaryButton;
    public final HyperionButton videoDetailSecondaryButton;
    public final TextView videoErrorMessage;
    public final TextView videoPlayPause;
    public final VideoDisneyView videoPlayerView;
    public final TextView videoPopUpImage;
    public final TextView videoPopUpMessage;
    public final TextView videoRetry;
    public final CardView videoRotationCueContainer;
    public final AppCompatSeekBar videoSeekbar;
    public final TextView videoTime;
    public final TextView videoTotalTime;
    public final TextView videoVolume;
    public final TextView videoVolumeLandscape;
    public final ProgressBar volumeProgressBar;
    public final ConstraintLayout volumeProgressBarWrapper;

    private ActivityVideoPlayerBinding(ConstraintLayout rootView, ConstraintLayout buttonsWrapper, TextView closeVideoButton, TextView closedCaptionButton, TextView closedCaptionLandscapeButton, ConstraintLayout ctasLandscapeWrapper, ConstraintLayout ctasWrapper, Barrier ctasWrapperBarrier, ConstraintLayout errorAndLoadingBackground, ConstraintLayout flexSpace, View gradientVw, TextView iconLeftBackward, TextView iconRightForward, TextView iconVideoBackward, TextView iconVideoForward, LottieAnimationView imageView, AppCompatImageView leftBackwardBackground, ConstraintLayout leftTap, Loader loadingProgress, ConstraintLayout mediaContentWrapper, ConstraintLayout mediaPlayerWrapper, View minCtaWrapperHeightView, AppCompatImageView rightForwardBackground, ConstraintLayout rightTap, ConstraintLayout tapWrapper, ConstraintLayout uiContainer, ConstraintLayout videoCtasWrapper, HyperionButton videoDetailLandscapePrimaryButton, HyperionButton videoDetailLandscapeSecondaryButton, HyperionButton videoDetailPrimaryButton, HyperionButton videoDetailSecondaryButton, TextView videoErrorMessage, TextView videoPlayPause, VideoDisneyView videoPlayerView, TextView videoPopUpImage, TextView videoPopUpMessage, TextView videoRetry, CardView videoRotationCueContainer, AppCompatSeekBar videoSeekbar, TextView videoTime, TextView videoTotalTime, TextView videoVolume, TextView videoVolumeLandscape, ProgressBar volumeProgressBar, ConstraintLayout volumeProgressBarWrapper) {
        this.rootView = rootView;
        this.buttonsWrapper = buttonsWrapper;
        this.closeVideoButton = closeVideoButton;
        this.closedCaptionButton = closedCaptionButton;
        this.closedCaptionLandscapeButton = closedCaptionLandscapeButton;
        this.ctasLandscapeWrapper = ctasLandscapeWrapper;
        this.ctasWrapper = ctasWrapper;
        this.ctasWrapperBarrier = ctasWrapperBarrier;
        this.errorAndLoadingBackground = errorAndLoadingBackground;
        this.flexSpace = flexSpace;
        this.gradientVw = gradientVw;
        this.iconLeftBackward = iconLeftBackward;
        this.iconRightForward = iconRightForward;
        this.iconVideoBackward = iconVideoBackward;
        this.iconVideoForward = iconVideoForward;
        this.imageView = imageView;
        this.leftBackwardBackground = leftBackwardBackground;
        this.leftTap = leftTap;
        this.loadingProgress = loadingProgress;
        this.mediaContentWrapper = mediaContentWrapper;
        this.mediaPlayerWrapper = mediaPlayerWrapper;
        this.minCtaWrapperHeightView = minCtaWrapperHeightView;
        this.rightForwardBackground = rightForwardBackground;
        this.rightTap = rightTap;
        this.tapWrapper = tapWrapper;
        this.uiContainer = uiContainer;
        this.videoCtasWrapper = videoCtasWrapper;
        this.videoDetailLandscapePrimaryButton = videoDetailLandscapePrimaryButton;
        this.videoDetailLandscapeSecondaryButton = videoDetailLandscapeSecondaryButton;
        this.videoDetailPrimaryButton = videoDetailPrimaryButton;
        this.videoDetailSecondaryButton = videoDetailSecondaryButton;
        this.videoErrorMessage = videoErrorMessage;
        this.videoPlayPause = videoPlayPause;
        this.videoPlayerView = videoPlayerView;
        this.videoPopUpImage = videoPopUpImage;
        this.videoPopUpMessage = videoPopUpMessage;
        this.videoRetry = videoRetry;
        this.videoRotationCueContainer = videoRotationCueContainer;
        this.videoSeekbar = videoSeekbar;
        this.videoTime = videoTime;
        this.videoTotalTime = videoTotalTime;
        this.videoVolume = videoVolume;
        this.videoVolumeLandscape = videoVolumeLandscape;
        this.volumeProgressBar = volumeProgressBar;
        this.volumeProgressBarWrapper = volumeProgressBarWrapper;
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityVideoPlayerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityVideoPlayerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R$layout.activity_video_player, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityVideoPlayerBinding bind(View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R$id.buttons_wrapper;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R$id.closeVideoButton;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
            if (textView != null) {
                i = R$id.closedCaptionButton;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R$id.closedCaptionLandscapeButton;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R$id.ctas_landscape_wrapper;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                        if (constraintLayout2 != null) {
                            i = R$id.ctas_wrapper;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                            if (constraintLayout3 != null) {
                                i = R$id.ctas_wrapper_barrier;
                                Barrier barrier = (Barrier) ViewBindings.findChildViewById(rootView, i);
                                if (barrier != null) {
                                    i = R$id.errorAndLoadingBackground;
                                    ConstraintLayout constraintLayout4 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                    if (constraintLayout4 != null) {
                                        i = R$id.flex_space;
                                        ConstraintLayout constraintLayout5 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                        if (constraintLayout5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(rootView, (i = R$id.gradient_vw))) != null) {
                                            i = R$id.icon_left_backward;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R$id.icon_right_forward;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R$id.icon_video_backward;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R$id.icon_video_forward;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            i = R$id.image_view;
                                                            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, i);
                                                            if (lottieAnimationView != null) {
                                                                i = R$id.left_backward_background;
                                                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                                                if (appCompatImageView != null) {
                                                                    i = R$id.leftTap;
                                                                    ConstraintLayout constraintLayout6 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                    if (constraintLayout6 != null) {
                                                                        i = R$id.loadingProgress;
                                                                        Loader loader = (Loader) ViewBindings.findChildViewById(rootView, i);
                                                                        if (loader != null) {
                                                                            i = R$id.media_content_wrapper;
                                                                            ConstraintLayout constraintLayout7 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                            if (constraintLayout7 != null) {
                                                                                i = R$id.media_player_wrapper;
                                                                                ConstraintLayout constraintLayout8 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                if (constraintLayout8 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(rootView, (i = R$id.min_cta_wrapper_height_view))) != null) {
                                                                                    i = R$id.right_forward_background;
                                                                                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(rootView, i);
                                                                                    if (appCompatImageView2 != null) {
                                                                                        i = R$id.rightTap;
                                                                                        ConstraintLayout constraintLayout9 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                        if (constraintLayout9 != null) {
                                                                                            i = R$id.tapWrapper;
                                                                                            ConstraintLayout constraintLayout10 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                            if (constraintLayout10 != null) {
                                                                                                ConstraintLayout constraintLayout11 = (ConstraintLayout) rootView;
                                                                                                i = R$id.video_ctas_wrapper;
                                                                                                ConstraintLayout constraintLayout12 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                if (constraintLayout12 != null) {
                                                                                                    i = R$id.videoDetailLandscapePrimaryButton;
                                                                                                    HyperionButton hyperionButton = (HyperionButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                    if (hyperionButton != null) {
                                                                                                        i = R$id.videoDetailLandscapeSecondaryButton;
                                                                                                        HyperionButton hyperionButton2 = (HyperionButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                        if (hyperionButton2 != null) {
                                                                                                            i = R$id.videoDetailPrimaryButton;
                                                                                                            HyperionButton hyperionButton3 = (HyperionButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                            if (hyperionButton3 != null) {
                                                                                                                i = R$id.videoDetailSecondaryButton;
                                                                                                                HyperionButton hyperionButton4 = (HyperionButton) ViewBindings.findChildViewById(rootView, i);
                                                                                                                if (hyperionButton4 != null) {
                                                                                                                    i = R$id.videoErrorMessage;
                                                                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                    if (textView8 != null) {
                                                                                                                        i = R$id.videoPlayPause;
                                                                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                        if (textView9 != null) {
                                                                                                                            i = R$id.videoPlayerView;
                                                                                                                            VideoDisneyView videoDisneyView = (VideoDisneyView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                            if (videoDisneyView != null) {
                                                                                                                                i = R$id.video_pop_up_image;
                                                                                                                                TextView textView10 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                if (textView10 != null) {
                                                                                                                                    i = R$id.video_pop_up_message;
                                                                                                                                    TextView textView11 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                    if (textView11 != null) {
                                                                                                                                        i = R$id.videoRetry;
                                                                                                                                        TextView textView12 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                        if (textView12 != null) {
                                                                                                                                            i = R$id.video_rotation_cue_container;
                                                                                                                                            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                            if (cardView != null) {
                                                                                                                                                i = R$id.video_seekbar;
                                                                                                                                                AppCompatSeekBar appCompatSeekBar = (AppCompatSeekBar) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                if (appCompatSeekBar != null) {
                                                                                                                                                    i = R$id.videoTime;
                                                                                                                                                    TextView textView13 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                    if (textView13 != null) {
                                                                                                                                                        i = R$id.videoTotalTime;
                                                                                                                                                        TextView textView14 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                        if (textView14 != null) {
                                                                                                                                                            i = R$id.videoVolume;
                                                                                                                                                            TextView textView15 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                            if (textView15 != null) {
                                                                                                                                                                i = R$id.videoVolumeLandscape;
                                                                                                                                                                TextView textView16 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                if (textView16 != null) {
                                                                                                                                                                    i = R$id.volumeProgressBar;
                                                                                                                                                                    ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                    if (progressBar != null) {
                                                                                                                                                                        i = R$id.volumeProgressBarWrapper;
                                                                                                                                                                        ConstraintLayout constraintLayout13 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, i);
                                                                                                                                                                        if (constraintLayout13 != null) {
                                                                                                                                                                            return new ActivityVideoPlayerBinding(constraintLayout11, constraintLayout, textView, textView2, textView3, constraintLayout2, constraintLayout3, barrier, constraintLayout4, constraintLayout5, viewFindChildViewById, textView4, textView5, textView6, textView7, lottieAnimationView, appCompatImageView, constraintLayout6, loader, constraintLayout7, constraintLayout8, viewFindChildViewById2, appCompatImageView2, constraintLayout9, constraintLayout10, constraintLayout11, constraintLayout12, hyperionButton, hyperionButton2, hyperionButton3, hyperionButton4, textView8, textView9, videoDisneyView, textView10, textView11, textView12, cardView, appCompatSeekBar, textView13, textView14, textView15, textView16, progressBar, constraintLayout13);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}
