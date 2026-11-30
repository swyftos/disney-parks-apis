package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.support.dashboard.ActionsView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryFooterChangeParksBinding implements a {
    public final ActionsView changeParksFooterAction;
    public final ImageView lampImage;
    public final LinearLayout linearLayout;
    public final TextView promptText;
    private final ConstraintLayout rootView;

    private ItineraryFooterChangeParksBinding(ConstraintLayout constraintLayout, ActionsView actionsView, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        this.rootView = constraintLayout;
        this.changeParksFooterAction = actionsView;
        this.lampImage = imageView;
        this.linearLayout = linearLayout;
        this.promptText = textView;
    }

    public static ItineraryFooterChangeParksBinding bind(View view) {
        int i = R.id.change_parks_footer_action;
        ActionsView actionsViewA = b.a(view, i);
        if (actionsViewA != null) {
            i = R.id.lamp_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.linearLayout;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.prompt_text;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new ItineraryFooterChangeParksBinding((ConstraintLayout) view, actionsViewA, imageView, linearLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryFooterChangeParksBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryFooterChangeParksBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_footer_change_parks, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
