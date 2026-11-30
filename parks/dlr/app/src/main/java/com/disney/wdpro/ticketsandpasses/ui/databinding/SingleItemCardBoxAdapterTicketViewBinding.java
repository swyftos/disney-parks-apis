package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class SingleItemCardBoxAdapterTicketViewBinding implements a {
    public final ImageView barcodeImage;
    public final TextView barcodeNumber;
    public final TextView barcodeValidityText;
    public final TextView cardName;
    public final CardView cardView;
    public final TextView daysRemaining;
    public final TextView daysRemainingText;
    public final LinearLayout layoutTicketHeader;
    public final TextView ownerName;
    private final LinearLayout rootView;
    public final TextView separator2;
    public final TextView ticketAgeGroup;
    public final TextView ticketValidityDate;

    private SingleItemCardBoxAdapterTicketViewBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, CardView cardView, TextView textView4, TextView textView5, LinearLayout linearLayout2, TextView textView6, TextView textView7, TextView textView8, TextView textView9) {
        this.rootView = linearLayout;
        this.barcodeImage = imageView;
        this.barcodeNumber = textView;
        this.barcodeValidityText = textView2;
        this.cardName = textView3;
        this.cardView = cardView;
        this.daysRemaining = textView4;
        this.daysRemainingText = textView5;
        this.layoutTicketHeader = linearLayout2;
        this.ownerName = textView6;
        this.separator2 = textView7;
        this.ticketAgeGroup = textView8;
        this.ticketValidityDate = textView9;
    }

    public static SingleItemCardBoxAdapterTicketViewBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.barcode_image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.barcode_number;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.barcode_validity_text;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    i = R.id.card_name;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null && (cardViewA = b.a(view, (i = R.id.card_view))) != null) {
                        i = R.id.days_remaining;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.days_remaining_text;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null) {
                                i = R.id.layout_ticket_header;
                                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                if (linearLayout != null) {
                                    i = R.id.owner_name;
                                    TextView textView6 = (TextView) b.a(view, i);
                                    if (textView6 != null) {
                                        i = R.id.separator2;
                                        TextView textView7 = (TextView) b.a(view, i);
                                        if (textView7 != null) {
                                            i = R.id.ticket_age_group;
                                            TextView textView8 = (TextView) b.a(view, i);
                                            if (textView8 != null) {
                                                i = R.id.ticket_validity_date;
                                                TextView textView9 = (TextView) b.a(view, i);
                                                if (textView9 != null) {
                                                    return new SingleItemCardBoxAdapterTicketViewBinding((LinearLayout) view, imageView, textView, textView2, textView3, cardViewA, textView4, textView5, linearLayout, textView6, textView7, textView8, textView9);
                                                }
                                            }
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

    public static SingleItemCardBoxAdapterTicketViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterTicketViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_ticket_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
