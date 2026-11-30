package com.disney.wdpro.opp.dine.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.opp.dine.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class MenuCardLayoutBinding implements a {
    public final LinearLayout lnrContainerDish;
    public final RelativeLayout regularPrice;
    private final LinearLayout rootView;
    public final View todayItemSeparator;
    public final TextView txtBottleCents;
    public final TextView txtBottlePrice;
    public final TextView txtDish;
    public final TextView txtDishCents;
    public final TextView txtDishElements;
    public final TextView txtDishPrice;
    public final TextView txtGlassCents;
    public final TextView txtGlassPrice;
    public final TextView txtPriceSeparator;
    public final RelativeLayout winePrice;

    private MenuCardLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, RelativeLayout relativeLayout2) {
        this.rootView = linearLayout;
        this.lnrContainerDish = linearLayout2;
        this.regularPrice = relativeLayout;
        this.todayItemSeparator = view;
        this.txtBottleCents = textView;
        this.txtBottlePrice = textView2;
        this.txtDish = textView3;
        this.txtDishCents = textView4;
        this.txtDishElements = textView5;
        this.txtDishPrice = textView6;
        this.txtGlassCents = textView7;
        this.txtGlassPrice = textView8;
        this.txtPriceSeparator = textView9;
        this.winePrice = relativeLayout2;
    }

    public static MenuCardLayoutBinding bind(View view) {
        View viewA;
        int i = R.id.lnr_container_dish;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.regular_price;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null && (viewA = b.a(view, (i = R.id.today_item_separator))) != null) {
                i = R.id.txt_bottle_cents;
                TextView textView = (TextView) b.a(view, i);
                if (textView != null) {
                    i = R.id.txt_bottle_price;
                    TextView textView2 = (TextView) b.a(view, i);
                    if (textView2 != null) {
                        i = R.id.txt_dish;
                        TextView textView3 = (TextView) b.a(view, i);
                        if (textView3 != null) {
                            i = R.id.txt_dish_cents;
                            TextView textView4 = (TextView) b.a(view, i);
                            if (textView4 != null) {
                                i = R.id.txt_dish_elements;
                                TextView textView5 = (TextView) b.a(view, i);
                                if (textView5 != null) {
                                    i = R.id.txt_dish_price;
                                    TextView textView6 = (TextView) b.a(view, i);
                                    if (textView6 != null) {
                                        i = R.id.txt_glass_cents;
                                        TextView textView7 = (TextView) b.a(view, i);
                                        if (textView7 != null) {
                                            i = R.id.txt_glass_price;
                                            TextView textView8 = (TextView) b.a(view, i);
                                            if (textView8 != null) {
                                                i = R.id.txt_price_separator;
                                                TextView textView9 = (TextView) b.a(view, i);
                                                if (textView9 != null) {
                                                    i = R.id.wine_price;
                                                    RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                                                    if (relativeLayout2 != null) {
                                                        return new MenuCardLayoutBinding((LinearLayout) view, linearLayout, relativeLayout, viewA, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, relativeLayout2);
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

    public static MenuCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MenuCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.menu_card_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
