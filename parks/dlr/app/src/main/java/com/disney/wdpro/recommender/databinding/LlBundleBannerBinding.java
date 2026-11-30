package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class LlBundleBannerBinding implements a {
    public final ConstraintLayout cardViewContent;
    public final ConstraintLayout containerBody;
    public final LinearLayout containerHeader;
    public final ConstraintLayout containerHeaderContent;
    public final ConstraintLayout containerMain;
    public final LinearLayout content;
    public final HyperionButton ctaActionButton;
    public final TextView ctaActionText;
    public final MAAssetView headerImage;
    public final TextView headerSubtitle;
    public final TextView headerTitle;
    public final MAAssetView imageView;
    public final CardView imageViewContainer;
    private final ConstraintLayout rootView;
    public final TextView tvDescription;
    public final MAAssetView tvHeaderIcon;
    public final TextView tvHeaderText;
    public final TextView tvSubmenu;
    public final TextView tvTitle;

    private LlBundleBannerBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, LinearLayout linearLayout, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, LinearLayout linearLayout2, HyperionButton hyperionButton, TextView textView, MAAssetView mAAssetView, TextView textView2, TextView textView3, MAAssetView mAAssetView2, CardView cardView, TextView textView4, MAAssetView mAAssetView3, TextView textView5, TextView textView6, TextView textView7) {
        this.rootView = constraintLayout;
        this.cardViewContent = constraintLayout2;
        this.containerBody = constraintLayout3;
        this.containerHeader = linearLayout;
        this.containerHeaderContent = constraintLayout4;
        this.containerMain = constraintLayout5;
        this.content = linearLayout2;
        this.ctaActionButton = hyperionButton;
        this.ctaActionText = textView;
        this.headerImage = mAAssetView;
        this.headerSubtitle = textView2;
        this.headerTitle = textView3;
        this.imageView = mAAssetView2;
        this.imageViewContainer = cardView;
        this.tvDescription = textView4;
        this.tvHeaderIcon = mAAssetView3;
        this.tvHeaderText = textView5;
        this.tvSubmenu = textView6;
        this.tvTitle = textView7;
    }

    public static LlBundleBannerBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        HyperionButton hyperionButtonA;
        MAAssetView mAAssetViewA;
        MAAssetView mAAssetViewA2;
        CardView cardViewA;
        MAAssetView mAAssetViewA3;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.container_body;
        ConstraintLayout constraintLayoutA3 = b.a(view, i);
        if (constraintLayoutA3 != null) {
            i = R.id.container_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null && (constraintLayoutA = b.a(view, (i = R.id.container_header_content))) != null && (constraintLayoutA2 = b.a(view, (i = R.id.container_main))) != null) {
                i = R.id.content;
                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                if (linearLayout2 != null && (hyperionButtonA = b.a(view, (i = R.id.cta_action_button))) != null) {
                    i = R.id.cta_action_text;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null && (mAAssetViewA = b.a(view, (i = R.id.header_image))) != null) {
                        i = R.id.header_subtitle;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.header_title;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null && (mAAssetViewA2 = b.a(view, (i = R.id.image_view))) != null && (cardViewA = b.a(view, (i = R.id.image_view_container))) != null) {
                                i = R.id.tv_description;
                                TextView textView4 = (TextView) b.a(view, i);
                                if (textView4 != null && (mAAssetViewA3 = b.a(view, (i = R.id.tv_header_icon))) != null) {
                                    i = R.id.tv_header_text;
                                    TextView textView5 = (TextView) b.a(view, i);
                                    if (textView5 != null) {
                                        i = R.id.tv_submenu;
                                        TextView textView6 = (TextView) b.a(view, i);
                                        if (textView6 != null) {
                                            i = R.id.tv_title;
                                            TextView textView7 = (TextView) b.a(view, i);
                                            if (textView7 != null) {
                                                return new LlBundleBannerBinding(constraintLayout, constraintLayout, constraintLayoutA3, linearLayout, constraintLayoutA, constraintLayoutA2, linearLayout2, hyperionButtonA, textView, mAAssetViewA, textView2, textView3, mAAssetViewA2, cardViewA, textView4, mAAssetViewA3, textView5, textView6, textView7);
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

    public static LlBundleBannerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LlBundleBannerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ll_bundle_banner, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
