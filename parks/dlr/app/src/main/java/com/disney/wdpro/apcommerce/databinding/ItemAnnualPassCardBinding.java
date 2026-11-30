package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.support.views.flipcard.FlippableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemAnnualPassCardBinding implements a {
    public final TextView blockoutCalendarClosures;
    public final TextView buttonBlockoutCalendar;
    public final FlippableView customCardView;
    public final LinearLayout linearLayoutBenefitItems;
    private final LinearLayout rootView;
    public final LinearLayout viewBlockoutDatesLayout;

    private ItemAnnualPassCardBinding(LinearLayout linearLayout, TextView textView, TextView textView2, FlippableView flippableView, LinearLayout linearLayout2, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.blockoutCalendarClosures = textView;
        this.buttonBlockoutCalendar = textView2;
        this.customCardView = flippableView;
        this.linearLayoutBenefitItems = linearLayout2;
        this.viewBlockoutDatesLayout = linearLayout3;
    }

    public static ItemAnnualPassCardBinding bind(View view) {
        FlippableView flippableViewA;
        int i = R.id.blockout_calendar_closures;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.button_blockout_calendar;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null && (flippableViewA = b.a(view, (i = R.id.custom_card_view))) != null) {
                i = R.id.linear_layout_benefit_items;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.view_blockout_dates_layout;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        return new ItemAnnualPassCardBinding((LinearLayout) view, textView, textView2, flippableViewA, linearLayout, linearLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemAnnualPassCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemAnnualPassCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_annual_pass_card, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
