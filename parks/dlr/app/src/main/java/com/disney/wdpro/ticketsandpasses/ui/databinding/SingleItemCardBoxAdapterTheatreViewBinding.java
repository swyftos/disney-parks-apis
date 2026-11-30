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
public final class SingleItemCardBoxAdapterTheatreViewBinding implements a {
    public final ImageView barcodeImage;
    public final TextView barcodeNumber;
    public final CardView cardView;
    public final LinearLayout layoutTicketHeader;
    public final TextView playDate;
    public final TextView playTitle;
    private final LinearLayout rootView;
    public final TextView sectionName;
    public final TextView separator;

    private SingleItemCardBoxAdapterTheatreViewBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, CardView cardView, LinearLayout linearLayout2, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.barcodeImage = imageView;
        this.barcodeNumber = textView;
        this.cardView = cardView;
        this.layoutTicketHeader = linearLayout2;
        this.playDate = textView2;
        this.playTitle = textView3;
        this.sectionName = textView4;
        this.separator = textView5;
    }

    public static SingleItemCardBoxAdapterTheatreViewBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.barcode_image;
        ImageView imageView = (ImageView) b.a(view, i);
        if (imageView != null) {
            i = R.id.barcode_number;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (cardViewA = b.a(view, (i = R.id.card_view))) != null) {
                i = R.id.layout_ticket_header;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.play_date;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.play_title;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.section_name;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.separator;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    return new SingleItemCardBoxAdapterTheatreViewBinding((LinearLayout) view, imageView, textView, cardViewA, linearLayout, textView2, textView3, textView4, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SingleItemCardBoxAdapterTheatreViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterTheatreViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_theatre_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
