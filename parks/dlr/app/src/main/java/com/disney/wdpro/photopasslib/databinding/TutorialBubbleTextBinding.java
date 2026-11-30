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
public final class TutorialBubbleTextBinding implements a {
    public final ConstraintLayout clBubbleContainer;
    public final ConstraintLayout clMainLayoutBubble;
    public final ImageView ivBubbleTriangle;
    public final ImageView ivTutorialNextRoundbutton;
    private final View rootView;
    public final GlueTextView tvBubbleText;

    private TutorialBubbleTextBinding(View view, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, ImageView imageView2, GlueTextView glueTextView) {
        this.rootView = view;
        this.clBubbleContainer = constraintLayout;
        this.clMainLayoutBubble = constraintLayout2;
        this.ivBubbleTriangle = imageView;
        this.ivTutorialNextRoundbutton = imageView2;
        this.tvBubbleText = glueTextView;
    }

    public static TutorialBubbleTextBinding bind(View view) {
        ConstraintLayout constraintLayoutA;
        GlueTextView glueTextViewA;
        int i = R.id.cl_bubble_container;
        ConstraintLayout constraintLayoutA2 = b.a(view, i);
        if (constraintLayoutA2 != null && (constraintLayoutA = b.a(view, (i = R.id.cl_main_layout_bubble))) != null) {
            i = R.id.iv_bubble_triangle;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.iv_tutorial_next_roundbutton;
                ImageView imageView2 = (ImageView) b.a(view, i);
                if (imageView2 != null && (glueTextViewA = b.a(view, (i = R.id.tv_bubble_text))) != null) {
                    return new TutorialBubbleTextBinding(view, constraintLayoutA2, constraintLayoutA, imageView, imageView2, glueTextViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static TutorialBubbleTextBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.tutorial_bubble_text, viewGroup);
        return bind(viewGroup);
    }

    public View getRoot() {
        return this.rootView;
    }
}
