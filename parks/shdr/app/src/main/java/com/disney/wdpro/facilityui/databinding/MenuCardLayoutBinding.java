package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class MenuCardLayoutBinding implements ViewBinding {
    public final LinearLayout lnrContainerDish;
    public final RelativeLayout regularPrice;
    private final LinearLayout rootView;
    public final View todayItemSeparator;
    public final TextView txtBottlePrice;
    public final TextView txtDish;
    public final TextView txtDishCents;
    public final TextView txtDishElements;
    public final TextView txtDishPrice;
    public final TextView txtGlassPrice;
    public final RelativeLayout winePrice;

    private MenuCardLayoutBinding(LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, RelativeLayout relativeLayout2) {
        this.rootView = linearLayout;
        this.lnrContainerDish = linearLayout2;
        this.regularPrice = relativeLayout;
        this.todayItemSeparator = view;
        this.txtBottlePrice = textView;
        this.txtDish = textView2;
        this.txtDishCents = textView3;
        this.txtDishElements = textView4;
        this.txtDishPrice = textView5;
        this.txtGlassPrice = textView6;
        this.winePrice = relativeLayout2;
    }

    public static MenuCardLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.lnr_container_dish;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.regular_price;
            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
            if (relativeLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.today_item_separator))) != null) {
                i = R.id.txt_bottle_price;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.txt_dish;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.txt_dish_cents;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.txt_dish_elements;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.txt_dish_price;
                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView5 != null) {
                                    i = R.id.txt_glass_price;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView6 != null) {
                                        i = R.id.wine_price;
                                        RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                        if (relativeLayout2 != null) {
                                            return new MenuCardLayoutBinding((LinearLayout) view, linearLayout, relativeLayout, viewFindChildViewById, textView, textView2, textView3, textView4, textView5, textView6, relativeLayout2);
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

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
