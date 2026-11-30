package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.my_plans_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class RowPersonalScheduleCardBinding implements a {
    public final LinearLayout containerItineraryCardAttributes;
    private final CardView rootView;
    public final TextView tvPersonalScheduleLand;
    public final TextView tvPersonalScheduleName;

    private RowPersonalScheduleCardBinding(CardView cardView, LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.rootView = cardView;
        this.containerItineraryCardAttributes = linearLayout;
        this.tvPersonalScheduleLand = textView;
        this.tvPersonalScheduleName = textView2;
    }

    public static RowPersonalScheduleCardBinding bind(View view) {
        int i = R.id.container_itinerary_card_attributes;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.tv_personal_schedule_land;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.tv_personal_schedule_name;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new RowPersonalScheduleCardBinding((CardView) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RowPersonalScheduleCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowPersonalScheduleCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_personal_schedule_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
