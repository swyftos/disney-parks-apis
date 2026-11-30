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
public final class ItineraryGeniePlusReminderHeaderBinding implements a {
    public final ConstraintLayout geniePlusReminderHeader;
    public final TextView geniePlusReminderHeaderImage;
    public final TextView geniePlusReminderHeaderSubtitle;
    public final TextView geniePlusReminderHeaderTitle;
    private final ConstraintLayout rootView;

    private ItineraryGeniePlusReminderHeaderBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.rootView = constraintLayout;
        this.geniePlusReminderHeader = constraintLayout2;
        this.geniePlusReminderHeaderImage = textView;
        this.geniePlusReminderHeaderSubtitle = textView2;
        this.geniePlusReminderHeaderTitle = textView3;
    }

    public static ItineraryGeniePlusReminderHeaderBinding bind(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.genie_plus_reminder_header_image;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.genie_plus_reminder_header_subtitle;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.genie_plus_reminder_header_title;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    return new ItineraryGeniePlusReminderHeaderBinding(constraintLayout, constraintLayout, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItineraryGeniePlusReminderHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItineraryGeniePlusReminderHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.itinerary_genie_plus_reminder_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
