package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.util.MerlinCurveOverlay;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ViewCardTodayPlansBinding implements a {
    public final ConstraintLayout containerCta;
    public final ImageView imTodayCardIcon;
    private final ConstraintLayout rootView;
    public final TextView tvTodayCardActionLink;
    public final TextView tvTodayCardMainTitle;
    public final MerlinCurveOverlay viewCurveOverlay;

    private ViewCardTodayPlansBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView, TextView textView2, MerlinCurveOverlay merlinCurveOverlay) {
        this.rootView = constraintLayout;
        this.containerCta = constraintLayout2;
        this.imTodayCardIcon = imageView;
        this.tvTodayCardActionLink = textView;
        this.tvTodayCardMainTitle = textView2;
        this.viewCurveOverlay = merlinCurveOverlay;
    }

    public static ViewCardTodayPlansBinding bind(View view) {
        int i = R.id.container_cta;
        ConstraintLayout constraintLayoutA = b.a(view, i);
        if (constraintLayoutA != null) {
            i = R.id.im_today_card_icon;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.tv_today_card_action_link;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.tv_today_card_main_title;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.view_curve_overlay;
                        MerlinCurveOverlay merlinCurveOverlay = (MerlinCurveOverlay) b.a(view, i);
                        if (merlinCurveOverlay != null) {
                            return new ViewCardTodayPlansBinding((ConstraintLayout) view, constraintLayoutA, imageView, textView, textView2, merlinCurveOverlay);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ViewCardTodayPlansBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCardTodayPlansBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_card_today_plans, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
