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
public final class SingleItemCardBoxAdapterPassViewBinding implements a {
    public final TextView ageGroup;
    public final TextView apValidityDate;
    public final ImageView barcodeImage;
    public final TextView barcodeNumber;
    public final TextView barcodeValidityText;
    public final TextView cardName;
    public final CardView cardView;
    public final TextView daysRemaining;
    public final TextView daysRemainingText;
    public final LinearLayout layoutAnnualPassHeader;
    public final TextView ownerName;
    private final LinearLayout rootView;
    public final TextView separator2;
    public final TextView useCount;

    private SingleItemCardBoxAdapterPassViewBinding(LinearLayout linearLayout, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4, TextView textView5, CardView cardView, TextView textView6, TextView textView7, LinearLayout linearLayout2, TextView textView8, TextView textView9, TextView textView10) {
        this.rootView = linearLayout;
        this.ageGroup = textView;
        this.apValidityDate = textView2;
        this.barcodeImage = imageView;
        this.barcodeNumber = textView3;
        this.barcodeValidityText = textView4;
        this.cardName = textView5;
        this.cardView = cardView;
        this.daysRemaining = textView6;
        this.daysRemainingText = textView7;
        this.layoutAnnualPassHeader = linearLayout2;
        this.ownerName = textView8;
        this.separator2 = textView9;
        this.useCount = textView10;
    }

    public static SingleItemCardBoxAdapterPassViewBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.age_group;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.ap_validity_date;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.barcode_image;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.barcode_number;
                    TextView textView3 = (TextView) b.a(view, i);
                    if (textView3 != null) {
                        i = R.id.barcode_validity_text;
                        TextView textView4 = (TextView) b.a(view, i);
                        if (textView4 != null) {
                            i = R.id.card_name;
                            TextView textView5 = (TextView) b.a(view, i);
                            if (textView5 != null && (cardViewA = b.a(view, (i = R.id.card_view))) != null) {
                                i = R.id.days_remaining;
                                TextView textView6 = (TextView) b.a(view, i);
                                if (textView6 != null) {
                                    i = R.id.days_remaining_text;
                                    TextView textView7 = (TextView) b.a(view, i);
                                    if (textView7 != null) {
                                        i = R.id.layout_annual_pass_header;
                                        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.owner_name;
                                            TextView textView8 = (TextView) b.a(view, i);
                                            if (textView8 != null) {
                                                i = R.id.separator2;
                                                TextView textView9 = (TextView) b.a(view, i);
                                                if (textView9 != null) {
                                                    i = R.id.use_count;
                                                    TextView textView10 = (TextView) b.a(view, i);
                                                    if (textView10 != null) {
                                                        return new SingleItemCardBoxAdapterPassViewBinding((LinearLayout) view, textView, textView2, imageView, textView3, textView4, textView5, cardViewA, textView6, textView7, linearLayout, textView8, textView9, textView10);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SingleItemCardBoxAdapterPassViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SingleItemCardBoxAdapterPassViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.single_item_card_box_adapter_pass_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
