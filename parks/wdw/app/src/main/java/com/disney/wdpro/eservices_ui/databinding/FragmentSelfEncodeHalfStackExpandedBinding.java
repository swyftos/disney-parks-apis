package com.disney.wdpro.eservices_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: classes36.dex */
public final class FragmentSelfEncodeHalfStackExpandedBinding implements a {
    private final ConstraintLayout rootView;
    public final HyperionButton selfLinkAction;
    public final CircleImageView selfLinkAvatarImage;
    public final View selfLinkCard;
    public final View selfLinkCardBackground;
    public final View selfLinkCardExpanded;
    public final Guideline selfLinkCardGuideline;
    public final TextView selfLinkClose;
    public final ConstraintLayout selfLinkContent;
    public final TextView selfLinkDescription;
    public final Group selfLinkGroupCard;
    public final ImageView selfLinkMbImage;
    public final TextView selfLinkTitle;

    private FragmentSelfEncodeHalfStackExpandedBinding(ConstraintLayout constraintLayout, HyperionButton hyperionButton, CircleImageView circleImageView, View view, View view2, View view3, Guideline guideline, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, Group group, ImageView imageView, TextView textView3) {
        this.rootView = constraintLayout;
        this.selfLinkAction = hyperionButton;
        this.selfLinkAvatarImage = circleImageView;
        this.selfLinkCard = view;
        this.selfLinkCardBackground = view2;
        this.selfLinkCardExpanded = view3;
        this.selfLinkCardGuideline = guideline;
        this.selfLinkClose = textView;
        this.selfLinkContent = constraintLayout2;
        this.selfLinkDescription = textView2;
        this.selfLinkGroupCard = group;
        this.selfLinkMbImage = imageView;
        this.selfLinkTitle = textView3;
    }

    public static FragmentSelfEncodeHalfStackExpandedBinding bind(View view) {
        CircleImageView circleImageViewA;
        View viewA;
        View viewA2;
        View viewA3;
        Guideline guidelineA;
        Group groupA;
        int i = R.id.self_link_action;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null && (circleImageViewA = b.a(view, (i = R.id.self_link_avatar_image))) != null && (viewA = b.a(view, (i = R.id.self_link_card))) != null && (viewA2 = b.a(view, (i = R.id.self_link_card_background))) != null && (viewA3 = b.a(view, (i = R.id.self_link_card_expanded))) != null && (guidelineA = b.a(view, (i = R.id.self_link_card_guideline))) != null) {
            i = R.id.self_link_close;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = R.id.self_link_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (groupA = b.a(view, (i = R.id.self_link_group_card))) != null) {
                    i = R.id.self_link_mb_image;
                    ImageView imageView = (ImageView) b.a(view, i);
                    if (imageView != null) {
                        i = R.id.self_link_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            return new FragmentSelfEncodeHalfStackExpandedBinding(constraintLayout, hyperionButtonA, circleImageViewA, viewA, viewA2, viewA3, guidelineA, textView, constraintLayout, textView2, groupA, imageView, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentSelfEncodeHalfStackExpandedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSelfEncodeHalfStackExpandedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_self_encode_half_stack_expanded, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
