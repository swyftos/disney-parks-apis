package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemSelectPaymentAnnualPassBinding implements a {
    public final LinearLayout descriptionContainer;
    public final ImageView imageAvatar;
    public final RelativeLayout passholderLayout;
    private final FrameLayout rootView;
    public final LinearLayout savingsContainer;
    public final RelativeLayout selectPaymentItemLayout;
    public final TextView textValueApplied;
    public final TextView textviewAge;
    public final TextView textviewFullname;
    public final TextView textviewPassType;
    public final TextView textviewPrice;
    public final TextView textviewSpecialDiscount;

    private ItemSelectPaymentAnnualPassBinding(FrameLayout frameLayout, LinearLayout linearLayout, ImageView imageView, RelativeLayout relativeLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout2, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6) {
        this.rootView = frameLayout;
        this.descriptionContainer = linearLayout;
        this.imageAvatar = imageView;
        this.passholderLayout = relativeLayout;
        this.savingsContainer = linearLayout2;
        this.selectPaymentItemLayout = relativeLayout2;
        this.textValueApplied = textView;
        this.textviewAge = textView2;
        this.textviewFullname = textView3;
        this.textviewPassType = textView4;
        this.textviewPrice = textView5;
        this.textviewSpecialDiscount = textView6;
    }

    public static ItemSelectPaymentAnnualPassBinding bind(View view) {
        int i = R.id.description_container;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.image_avatar;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.passholder_layout;
                RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
                if (relativeLayout != null) {
                    i = R.id.savings_container;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.select_payment_item_layout;
                        RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                        if (relativeLayout2 != null) {
                            i = R.id.text_value_applied;
                            TextView textView = (TextView) b.a(view, i);
                            if (textView != null) {
                                i = R.id.textview_age;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    i = R.id.textview_fullname;
                                    TextView textView3 = (TextView) b.a(view, i);
                                    if (textView3 != null) {
                                        i = R.id.textview_pass_type;
                                        TextView textView4 = (TextView) b.a(view, i);
                                        if (textView4 != null) {
                                            i = R.id.textview_price;
                                            TextView textView5 = (TextView) b.a(view, i);
                                            if (textView5 != null) {
                                                i = R.id.textview_special_discount;
                                                TextView textView6 = (TextView) b.a(view, i);
                                                if (textView6 != null) {
                                                    return new ItemSelectPaymentAnnualPassBinding((FrameLayout) view, linearLayout, imageView, relativeLayout, linearLayout2, relativeLayout2, textView, textView2, textView3, textView4, textView5, textView6);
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

    public static ItemSelectPaymentAnnualPassBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemSelectPaymentAnnualPassBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_select_payment_annual_pass, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public FrameLayout getRoot() {
        return this.rootView;
    }
}
