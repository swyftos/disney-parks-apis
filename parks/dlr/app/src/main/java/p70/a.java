package p70;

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
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.Loader;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import h70.i;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class a implements z9.a {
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

    private a(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, Barrier barrier, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, View view, TextView textView4, TextView textView5, TextView textView6, TextView textView7, LottieAnimationView lottieAnimationView, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout7, Loader loader, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, View view2, AppCompatImageView appCompatImageView2, ConstraintLayout constraintLayout10, ConstraintLayout constraintLayout11, ConstraintLayout constraintLayout12, ConstraintLayout constraintLayout13, HyperionButton hyperionButton, HyperionButton hyperionButton2, HyperionButton hyperionButton3, HyperionButton hyperionButton4, TextView textView8, TextView textView9, VideoDisneyView videoDisneyView, TextView textView10, TextView textView11, TextView textView12, CardView cardView, AppCompatSeekBar appCompatSeekBar, TextView textView13, TextView textView14, TextView textView15, TextView textView16, ProgressBar progressBar, ConstraintLayout constraintLayout14) {
        this.rootView = constraintLayout;
        this.buttonsWrapper = constraintLayout2;
        this.closeVideoButton = textView;
        this.closedCaptionButton = textView2;
        this.closedCaptionLandscapeButton = textView3;
        this.ctasLandscapeWrapper = constraintLayout3;
        this.ctasWrapper = constraintLayout4;
        this.ctasWrapperBarrier = barrier;
        this.errorAndLoadingBackground = constraintLayout5;
        this.flexSpace = constraintLayout6;
        this.gradientVw = view;
        this.iconLeftBackward = textView4;
        this.iconRightForward = textView5;
        this.iconVideoBackward = textView6;
        this.iconVideoForward = textView7;
        this.imageView = lottieAnimationView;
        this.leftBackwardBackground = appCompatImageView;
        this.leftTap = constraintLayout7;
        this.loadingProgress = loader;
        this.mediaContentWrapper = constraintLayout8;
        this.mediaPlayerWrapper = constraintLayout9;
        this.minCtaWrapperHeightView = view2;
        this.rightForwardBackground = appCompatImageView2;
        this.rightTap = constraintLayout10;
        this.tapWrapper = constraintLayout11;
        this.uiContainer = constraintLayout12;
        this.videoCtasWrapper = constraintLayout13;
        this.videoDetailLandscapePrimaryButton = hyperionButton;
        this.videoDetailLandscapeSecondaryButton = hyperionButton2;
        this.videoDetailPrimaryButton = hyperionButton3;
        this.videoDetailSecondaryButton = hyperionButton4;
        this.videoErrorMessage = textView8;
        this.videoPlayPause = textView9;
        this.videoPlayerView = videoDisneyView;
        this.videoPopUpImage = textView10;
        this.videoPopUpMessage = textView11;
        this.videoRetry = textView12;
        this.videoRotationCueContainer = cardView;
        this.videoSeekbar = appCompatSeekBar;
        this.videoTime = textView13;
        this.videoTotalTime = textView14;
        this.videoVolume = textView15;
        this.videoVolumeLandscape = textView16;
        this.volumeProgressBar = progressBar;
        this.volumeProgressBarWrapper = constraintLayout14;
    }

    public static a a(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        Barrier barrierA;
        ConstraintLayout constraintLayoutA3;
        ConstraintLayout constraintLayoutA4;
        View viewA;
        LottieAnimationView lottieAnimationViewA;
        AppCompatImageView appCompatImageViewA;
        ConstraintLayout constraintLayoutA5;
        ConstraintLayout constraintLayoutA6;
        ConstraintLayout constraintLayoutA7;
        View viewA2;
        AppCompatImageView appCompatImageViewA2;
        ConstraintLayout constraintLayoutA8;
        ConstraintLayout constraintLayoutA9;
        CardView cardViewA;
        AppCompatSeekBar appCompatSeekBarA;
        ConstraintLayout constraintLayoutA10;
        int i = h70.g.buttons_wrapper;
        ConstraintLayout constraintLayoutA11 = z9.b.a(view, i);
        if (constraintLayoutA11 != null) {
            i = h70.g.closeVideoButton;
            TextView textView = (TextView) z9.b.a(view, i);
            if (textView != null) {
                i = h70.g.closedCaptionButton;
                TextView textView2 = (TextView) z9.b.a(view, i);
                if (textView2 != null) {
                    i = h70.g.closedCaptionLandscapeButton;
                    TextView textView3 = (TextView) z9.b.a(view, i);
                    if (textView3 != null && (constraintLayoutA = z9.b.a(view, (i = h70.g.ctas_landscape_wrapper))) != null && (constraintLayoutA2 = z9.b.a(view, (i = h70.g.ctas_wrapper))) != null && (barrierA = z9.b.a(view, (i = h70.g.ctas_wrapper_barrier))) != null && (constraintLayoutA3 = z9.b.a(view, (i = h70.g.errorAndLoadingBackground))) != null && (constraintLayoutA4 = z9.b.a(view, (i = h70.g.flex_space))) != null && (viewA = z9.b.a(view, (i = h70.g.gradient_vw))) != null) {
                        i = h70.g.icon_left_backward;
                        TextView textView4 = (TextView) z9.b.a(view, i);
                        if (textView4 != null) {
                            i = h70.g.icon_right_forward;
                            TextView textView5 = (TextView) z9.b.a(view, i);
                            if (textView5 != null) {
                                i = h70.g.icon_video_backward;
                                TextView textView6 = (TextView) z9.b.a(view, i);
                                if (textView6 != null) {
                                    i = h70.g.icon_video_forward;
                                    TextView textView7 = (TextView) z9.b.a(view, i);
                                    if (textView7 != null && (lottieAnimationViewA = z9.b.a(view, (i = h70.g.image_view))) != null && (appCompatImageViewA = z9.b.a(view, (i = h70.g.left_backward_background))) != null && (constraintLayoutA5 = z9.b.a(view, (i = h70.g.leftTap))) != null) {
                                        i = h70.g.loadingProgress;
                                        Loader loader = (Loader) z9.b.a(view, i);
                                        if (loader != null && (constraintLayoutA6 = z9.b.a(view, (i = h70.g.media_content_wrapper))) != null && (constraintLayoutA7 = z9.b.a(view, (i = h70.g.media_player_wrapper))) != null && (viewA2 = z9.b.a(view, (i = h70.g.min_cta_wrapper_height_view))) != null && (appCompatImageViewA2 = z9.b.a(view, (i = h70.g.right_forward_background))) != null && (constraintLayoutA8 = z9.b.a(view, (i = h70.g.rightTap))) != null && (constraintLayoutA9 = z9.b.a(view, (i = h70.g.tapWrapper))) != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                            i = h70.g.video_ctas_wrapper;
                                            ConstraintLayout constraintLayoutA12 = z9.b.a(view, i);
                                            if (constraintLayoutA12 != null) {
                                                i = h70.g.videoDetailLandscapePrimaryButton;
                                                HyperionButton hyperionButton = (HyperionButton) z9.b.a(view, i);
                                                if (hyperionButton != null) {
                                                    i = h70.g.videoDetailLandscapeSecondaryButton;
                                                    HyperionButton hyperionButton2 = (HyperionButton) z9.b.a(view, i);
                                                    if (hyperionButton2 != null) {
                                                        i = h70.g.videoDetailPrimaryButton;
                                                        HyperionButton hyperionButton3 = (HyperionButton) z9.b.a(view, i);
                                                        if (hyperionButton3 != null) {
                                                            i = h70.g.videoDetailSecondaryButton;
                                                            HyperionButton hyperionButton4 = (HyperionButton) z9.b.a(view, i);
                                                            if (hyperionButton4 != null) {
                                                                i = h70.g.videoErrorMessage;
                                                                TextView textView8 = (TextView) z9.b.a(view, i);
                                                                if (textView8 != null) {
                                                                    i = h70.g.videoPlayPause;
                                                                    TextView textView9 = (TextView) z9.b.a(view, i);
                                                                    if (textView9 != null) {
                                                                        i = h70.g.videoPlayerView;
                                                                        VideoDisneyView videoDisneyView = (VideoDisneyView) z9.b.a(view, i);
                                                                        if (videoDisneyView != null) {
                                                                            i = h70.g.video_pop_up_image;
                                                                            TextView textView10 = (TextView) z9.b.a(view, i);
                                                                            if (textView10 != null) {
                                                                                i = h70.g.video_pop_up_message;
                                                                                TextView textView11 = (TextView) z9.b.a(view, i);
                                                                                if (textView11 != null) {
                                                                                    i = h70.g.videoRetry;
                                                                                    TextView textView12 = (TextView) z9.b.a(view, i);
                                                                                    if (textView12 != null && (cardViewA = z9.b.a(view, (i = h70.g.video_rotation_cue_container))) != null && (appCompatSeekBarA = z9.b.a(view, (i = h70.g.video_seekbar))) != null) {
                                                                                        i = h70.g.videoTime;
                                                                                        TextView textView13 = (TextView) z9.b.a(view, i);
                                                                                        if (textView13 != null) {
                                                                                            i = h70.g.videoTotalTime;
                                                                                            TextView textView14 = (TextView) z9.b.a(view, i);
                                                                                            if (textView14 != null) {
                                                                                                i = h70.g.videoVolume;
                                                                                                TextView textView15 = (TextView) z9.b.a(view, i);
                                                                                                if (textView15 != null) {
                                                                                                    i = h70.g.videoVolumeLandscape;
                                                                                                    TextView textView16 = (TextView) z9.b.a(view, i);
                                                                                                    if (textView16 != null) {
                                                                                                        i = h70.g.volumeProgressBar;
                                                                                                        ProgressBar progressBar = (ProgressBar) z9.b.a(view, i);
                                                                                                        if (progressBar != null && (constraintLayoutA10 = z9.b.a(view, (i = h70.g.volumeProgressBarWrapper))) != null) {
                                                                                                            return new a(constraintLayout, constraintLayoutA11, textView, textView2, textView3, constraintLayoutA, constraintLayoutA2, barrierA, constraintLayoutA3, constraintLayoutA4, viewA, textView4, textView5, textView6, textView7, lottieAnimationViewA, appCompatImageViewA, constraintLayoutA5, loader, constraintLayoutA6, constraintLayoutA7, viewA2, appCompatImageViewA2, constraintLayoutA8, constraintLayoutA9, constraintLayout, constraintLayoutA12, hyperionButton, hyperionButton2, hyperionButton3, hyperionButton4, textView8, textView9, videoDisneyView, textView10, textView11, textView12, cardViewA, appCompatSeekBarA, textView13, textView14, textView15, textView16, progressBar, constraintLayoutA10);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static a c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static a d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(i.activity_video_player, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
