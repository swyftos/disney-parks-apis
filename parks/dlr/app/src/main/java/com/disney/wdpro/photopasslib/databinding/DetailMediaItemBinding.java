package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.ui.view.ScalableImageView;
import com.disney.wdpro.photopasslib.ui.view.VideoCardView;
import com.disney.wdpro.photopasslib.ui.view.VideoControlsView;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class DetailMediaItemBinding implements a {
    public final RelativeLayout detailBaseLayout;
    public final LinearLayout detailButtonsContainer;
    public final GlueTextView detailBuyPhotosButton;
    public final ImageButton detailCancelDownloadIcon;
    public final GlueTextView detailDownloadButton;
    public final DetailDownloadCompleteToastBinding detailDownloadCompleteToast;
    public final LinearLayout detailDownloadMediaContainer;
    public final TextView detailDownloadPercentText;
    public final ProgressBar detailDownloadProgressBar;
    public final LinearLayout detailDownloadProgressContainer;
    public final GlueTextView detailEzprintsButton;
    public final VideoCardView detailMediaVideoCard;
    public final GlueTextView detailMoreButton;
    public final VideoControlsView detailVideoController;
    public final ImageButton detailViewCloseButton;
    public final View horizontalGuide;
    public final ScalableImageView imgDetailMediaItem;
    private final RelativeLayout rootView;

    private DetailMediaItemBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, LinearLayout linearLayout, GlueTextView glueTextView, ImageButton imageButton, GlueTextView glueTextView2, DetailDownloadCompleteToastBinding detailDownloadCompleteToastBinding, LinearLayout linearLayout2, TextView textView, ProgressBar progressBar, LinearLayout linearLayout3, GlueTextView glueTextView3, VideoCardView videoCardView, GlueTextView glueTextView4, VideoControlsView videoControlsView, ImageButton imageButton2, View view, ScalableImageView scalableImageView) {
        this.rootView = relativeLayout;
        this.detailBaseLayout = relativeLayout2;
        this.detailButtonsContainer = linearLayout;
        this.detailBuyPhotosButton = glueTextView;
        this.detailCancelDownloadIcon = imageButton;
        this.detailDownloadButton = glueTextView2;
        this.detailDownloadCompleteToast = detailDownloadCompleteToastBinding;
        this.detailDownloadMediaContainer = linearLayout2;
        this.detailDownloadPercentText = textView;
        this.detailDownloadProgressBar = progressBar;
        this.detailDownloadProgressContainer = linearLayout3;
        this.detailEzprintsButton = glueTextView3;
        this.detailMediaVideoCard = videoCardView;
        this.detailMoreButton = glueTextView4;
        this.detailVideoController = videoControlsView;
        this.detailViewCloseButton = imageButton2;
        this.horizontalGuide = view;
        this.imgDetailMediaItem = scalableImageView;
    }

    public static DetailMediaItemBinding bind(View view) {
        GlueTextView glueTextViewA;
        GlueTextView glueTextViewA2;
        View viewA;
        GlueTextView glueTextViewA3;
        GlueTextView glueTextViewA4;
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.detail_buttons_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null && (glueTextViewA = b.a(view, (i = R.id.detail_buy_photos_button))) != null) {
            i = R.id.detail_cancel_download_icon;
            ImageButton imageButton = (ImageButton) b.a(view, i);
            if (imageButton != null && (glueTextViewA2 = b.a(view, (i = R.id.detail_download_button))) != null && (viewA = b.a(view, (i = R.id.detail_download_complete_toast))) != null) {
                DetailDownloadCompleteToastBinding detailDownloadCompleteToastBindingBind = DetailDownloadCompleteToastBinding.bind(viewA);
                i = R.id.detail_download_media_container;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null) {
                    i = R.id.detail_download_percent_text;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        i = R.id.detail_download_progress_bar;
                        ProgressBar progressBar = (ProgressBar) b.a(view, i);
                        if (progressBar != null) {
                            i = R.id.detail_download_progress_container;
                            LinearLayout linearLayout3 = (LinearLayout) b.a(view, i);
                            if (linearLayout3 != null && (glueTextViewA3 = b.a(view, (i = R.id.detail_ezprints_button))) != null) {
                                i = R.id.detail_media_video_card;
                                VideoCardView videoCardView = (VideoCardView) b.a(view, i);
                                if (videoCardView != null && (glueTextViewA4 = b.a(view, (i = R.id.detail_more_button))) != null) {
                                    i = R.id.detail_video_controller;
                                    VideoControlsView videoControlsView = (VideoControlsView) b.a(view, i);
                                    if (videoControlsView != null) {
                                        i = R.id.detail_view_close_button;
                                        ImageButton imageButton2 = (ImageButton) b.a(view, i);
                                        if (imageButton2 != null) {
                                            View viewA2 = b.a(view, R.id.horizontalGuide);
                                            i = R.id.imgDetailMediaItem;
                                            ScalableImageView scalableImageView = (ScalableImageView) b.a(view, i);
                                            if (scalableImageView != null) {
                                                return new DetailMediaItemBinding(relativeLayout, relativeLayout, linearLayout, glueTextViewA, imageButton, glueTextViewA2, detailDownloadCompleteToastBindingBind, linearLayout2, textView, progressBar, linearLayout3, glueTextViewA3, videoCardView, glueTextViewA4, videoControlsView, imageButton2, viewA2, scalableImageView);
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

    public static DetailMediaItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DetailMediaItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.detail_media_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
