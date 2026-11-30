package com.disney.wdpro.transportation.car_finder_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.transportation.car_finder_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class ItemLocationSelectedBinding implements a {
    public final LinearLayout imageContainer;
    public final TextView levelNumberText;
    public final ImageView locationImageView;
    public final TextView locationText;
    private final CardView rootView;
    public final TextView selectedButton;
    public final TextView selectedTitle;

    private ItemLocationSelectedBinding(CardView cardView, LinearLayout linearLayout, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = cardView;
        this.imageContainer = linearLayout;
        this.levelNumberText = textView;
        this.locationImageView = imageView;
        this.locationText = textView2;
        this.selectedButton = textView3;
        this.selectedTitle = textView4;
    }

    public static ItemLocationSelectedBinding bind(View view) {
        int i = R.id.image_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.level_number_text;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.location_image_view;
                ImageView imageView = (ImageView) b.a(view, i);
                if (imageView != null) {
                    i = R.id.location_text;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.selected_button;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.selected_title;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                return new ItemLocationSelectedBinding((CardView) view, linearLayout, textView, imageView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemLocationSelectedBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemLocationSelectedBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_location_selected, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public CardView getRoot() {
        return this.rootView;
    }
}
