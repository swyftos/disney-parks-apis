package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailsExtendedShowtimesInfoBinding implements a {
    public final LinearLayout extendedHoursLayoutContainer;
    public final TextView passDetailsEarlyEntryLabel;
    public final TextView passDetailsEarlyEntryValue;
    public final TextView passDetailsExtendedEveningHoursLabel;
    public final View passDetailsExtendedEveningHoursSeparator;
    public final TextView passDetailsExtendedEveningHoursValue;
    public final TextView passDetailsExtendedHoursHeader;
    public final TextView passDetailsSpecialTicketHoursLabel;
    public final View passDetailsSpecialTicketHoursSeparator;
    public final TextView passDetailsSpecialTicketHoursValue;
    private final LinearLayout rootView;

    private PassDetailsExtendedShowtimesInfoBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2, TextView textView3, View view, TextView textView4, TextView textView5, TextView textView6, View view2, TextView textView7) {
        this.rootView = linearLayout;
        this.extendedHoursLayoutContainer = linearLayout2;
        this.passDetailsEarlyEntryLabel = textView;
        this.passDetailsEarlyEntryValue = textView2;
        this.passDetailsExtendedEveningHoursLabel = textView3;
        this.passDetailsExtendedEveningHoursSeparator = view;
        this.passDetailsExtendedEveningHoursValue = textView4;
        this.passDetailsExtendedHoursHeader = textView5;
        this.passDetailsSpecialTicketHoursLabel = textView6;
        this.passDetailsSpecialTicketHoursSeparator = view2;
        this.passDetailsSpecialTicketHoursValue = textView7;
    }

    public static PassDetailsExtendedShowtimesInfoBinding bind(View view) {
        View viewA;
        View viewA2;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.pass_details_early_entry_label;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.pass_details_early_entry_value;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.pass_details_extended_evening_hours_label;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (viewA = b.a(view, (i = R.id.pass_details_extended_evening_hours_separator))) != null) {
                    i = R.id.pass_details_extended_evening_hours_value;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.pass_details_extended_hours_header;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.pass_details_special_ticket_hours_label;
                            TextView textView6 = (TextView) b.a(view, i);
                            if (textView6 != null && (viewA2 = b.a(view, (i = R.id.pass_details_special_ticket_hours_separator))) != null) {
                                i = R.id.pass_details_special_ticket_hours_value;
                                TextView textView7 = (TextView) b.a(view, i);
                                if (textView7 != null) {
                                    return new PassDetailsExtendedShowtimesInfoBinding(linearLayout, linearLayout, textView, textView2, textView3, viewA, textView4, textView5, textView6, viewA2, textView7);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static PassDetailsExtendedShowtimesInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailsExtendedShowtimesInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_details_extended_showtimes_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
