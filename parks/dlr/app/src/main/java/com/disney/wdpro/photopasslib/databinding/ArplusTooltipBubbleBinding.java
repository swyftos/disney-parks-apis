package com.disney.wdpro.photopasslib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.support.views.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ArplusTooltipBubbleBinding implements a {
    public final ImageView ivTriangle;
    private final ConstraintLayout rootView;
    public final ConstraintLayout tooltipBubble;
    public final GlueTextView tvBubbleText;
    public final LinearLayout tvConstraint;

    private ArplusTooltipBubbleBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, GlueTextView glueTextView, LinearLayout linearLayout) {
        this.rootView = constraintLayout;
        this.ivTriangle = imageView;
        this.tooltipBubble = constraintLayout2;
        this.tvBubbleText = glueTextView;
        this.tvConstraint = linearLayout;
    }

    public static ArplusTooltipBubbleBinding bind(View view) {
        int i = R.id.iv_triangle;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i = R.id.tv_bubble_text;
            GlueTextView glueTextViewA = b.a(view, i);
            if (glueTextViewA != null) {
                i = R.id.tv_constraint;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    return new ArplusTooltipBubbleBinding(constraintLayout, imageView, constraintLayout, glueTextViewA, linearLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ArplusTooltipBubbleBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ArplusTooltipBubbleBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.arplus_tooltip_bubble, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
