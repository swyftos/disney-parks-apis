package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SingleItemCardBoxAdapterWdwTicketAndPassViewBinding implements a {
    public final TextView barcodeValidityDate;
    public final TextView barcodeValidityText;
    public final TextView cardName;
    public final CardView cardView;
    public final TextView daysRemainingDay;
    public final TextView daysRemainingText;
    public final LinearLayout layoutPassHeader;
    public final TextView ownerName;
    private final LinearLayout rootView;
    public final LinearLayout validDateAndRemainingDayLayout;
    public final TextView validityDateText;

    private SingleItemCardBoxAdapterWdwTicketAndPassViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, CardView cardView, TextView textView4, TextView textView5, LinearLayout linearLayout2, TextView textView6, LinearLayout linearLayout3, TextView textView7) {
        this.rootView = linearLayout;
        this.barcodeValidityDate = textView;
        this.barcodeValidityText = textView2;
        this.cardName = textView3;
        this.cardView = cardView;
        this.daysRemainingDay = textView4;
        this.daysRemainingText = textView5;
        this.layoutPassHeader = linearLayout2;
        this.ownerName = textView6;
        this.validDateAndRemainingDayLayout = linearLayout3;
        this.validityDateText = textView7;
    }

    public static SingleItemCardBoxAdapterWdwTicketAndPassViewBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.barcode_validity_date;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.barcode_validity_text;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.card_name;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null && (cardViewA = b.a(view, (i = R.id.card_view))) != null) {
                    i = R.id.days_remaining_day;
                    TextView textView4 = (TextView) b.a(view, i);
                    if (textView4 != null) {
                        i = R.id.days_remaining_text;
                        TextView textView5 = (TextView) b.a(view, i);
                        if (textView5 != null) {
                            i = R.id.layout_pass_header;
                            LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                            if (linearLayout != null) {
                                i = R.id.owner_name;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    i = R.id.valid_date_and_remaining_day_layout;
                                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                    if (linearLayout2 != null) {
                                        i = R.id.validity_date_text;
                                        TextView textView7 = (TextView) b.a(view, i);
                                        if (textView7 != null) {
                                            return new SingleItemCardBoxAdapterWdwTicketAndPassViewBinding((LinearLayout) view, textView, textView2, textView3, cardViewA, textView4, textView5, linearLayout, textView6, linearLayout2, textView7);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SingleItemCardBoxAdapterWdwTicketAndPassViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterWdwTicketAndPassViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_wdw_ticket_and_pass_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
