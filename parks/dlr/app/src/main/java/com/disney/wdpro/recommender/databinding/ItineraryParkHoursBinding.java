package com.disney.wdpro.recommender.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.recommender.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
public final class ItineraryParkHoursBinding implements a {
    public final View parkAccessibilityText;
    public final TextView parkTotalTime;
    public final TextView parkTotalTimeTitle;
    private final ConstraintLayout rootView;
    public final View upperDivider;
    public final TextView warningMessage;

    private ItineraryParkHoursBinding(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2, View view2, TextView textView3) {
        this.rootView = constraintLayout;
        this.parkAccessibilityText = view;
        this.parkTotalTime = textView;
        this.parkTotalTimeTitle = textView2;
        this.upperDivider = view2;
        this.warningMessage = textView3;
    }

    public static ItineraryParkHoursBinding bind(View view) {
        View viewA;
        int i = R.id.park_accessibility_text;
        View viewA2 = b.a(view, i);
        if (viewA2 != null) {
            i = R.id.park_total_time;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.park_total_time_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null && (viewA = b.a(view, (i = R.id.upper_divider))) != null) {
                    i = R.id.warning_message;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        return new ItineraryParkHoursBinding((ConstraintLayout) view, viewA2, textView, textView2, viewA, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryParkHoursBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryParkHoursBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_park_hours, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
