package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryErrorHeaderBinding implements a {
    public final TextView itineraryErrorDescriptionText;
    public final LinearLayout itineraryErrorHeader;
    public final TextView itineraryErrorHeaderText;
    public final TextView itineraryErrorIcon;
    public final Button itineraryReloadButton;
    private final ConstraintLayout rootView;

    private ItineraryErrorHeaderBinding(ConstraintLayout constraintLayout, TextView textView, LinearLayout linearLayout, TextView textView2, TextView textView3, Button button) {
        this.rootView = constraintLayout;
        this.itineraryErrorDescriptionText = textView;
        this.itineraryErrorHeader = linearLayout;
        this.itineraryErrorHeaderText = textView2;
        this.itineraryErrorIcon = textView3;
        this.itineraryReloadButton = button;
    }

    public static ItineraryErrorHeaderBinding bind(View view) {
        int i = R.id.itinerary_error_description_text;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.itinerary_error_header;
            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
            if (linearLayout != null) {
                i = R.id.itinerary_error_header_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.itinerary_error_icon;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.itinerary_reload_button;
                        Button button = (Button) b.a(view, i);
                        if (button != null) {
                            return new ItineraryErrorHeaderBinding((ConstraintLayout) view, textView, linearLayout, textView2, textView3, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryErrorHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryErrorHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_error_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
