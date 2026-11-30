package com.disney.commerce.hkdlcommercelib.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.commerce.hkdlcommercelib.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class CommerceProductInformationSummaryItemBinding implements a {
    public final View divider;
    public final TextView header;
    public final CardView imageContainer;
    public final ImageView imageView;
    public final TextView informationContent;
    public final TextView informationTitle;
    private final LinearLayout rootView;
    public final TextView subtitle;
    public final TextView title;

    private CommerceProductInformationSummaryItemBinding(LinearLayout linearLayout, View view, TextView textView, CardView cardView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.divider = view;
        this.header = textView;
        this.imageContainer = cardView;
        this.imageView = imageView;
        this.informationContent = textView2;
        this.informationTitle = textView3;
        this.subtitle = textView4;
        this.title = textView5;
    }

    public static CommerceProductInformationSummaryItemBinding bind(View view) {
        CardView cardViewA;
        int i = R.id.divider;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.header;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (cardViewA = b.a(view, (i = R.id.imageContainer))) != null) {
                i = R.id.imageView;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.informationContent;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.informationTitle;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.subtitle;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.title;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    return new CommerceProductInformationSummaryItemBinding((LinearLayout) view, viewA, textView, cardViewA, imageView, textView2, textView3, textView4, textView5);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static CommerceProductInformationSummaryItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static CommerceProductInformationSummaryItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.commerce_product_information_summary_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
