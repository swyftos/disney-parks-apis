package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.linkhelper.RichTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiPaymentInfoRecyclerItemBinding implements a {
    public final TextView dinePaymentTitle;
    public final ImageView imageCreditCard;
    public final LinearLayout layoutCreditCard;
    public final LinearLayout modsViewPaymentInfoPopulated;
    public final FrameLayout paymentDpayWidgetFragment;
    private final LinearLayout rootView;
    public final RichTextView tvGuestPoliciesLink;
    public final TextView txtCreditCard;

    private DineUiPaymentInfoRecyclerItemBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, FrameLayout frameLayout, RichTextView richTextView, TextView textView2) {
        this.rootView = linearLayout;
        this.dinePaymentTitle = textView;
        this.imageCreditCard = imageView;
        this.layoutCreditCard = linearLayout2;
        this.modsViewPaymentInfoPopulated = linearLayout3;
        this.paymentDpayWidgetFragment = frameLayout;
        this.tvGuestPoliciesLink = richTextView;
        this.txtCreditCard = textView2;
    }

    public static DineUiPaymentInfoRecyclerItemBinding bind(View view) {
        int i = R.id.dinePaymentTitle;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.image_credit_card;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.layout_credit_card;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.mods_view_payment_info_populated;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.payment_dpay_widget_fragment;
                        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                        if (frameLayout != null) {
                            i = R.id.tv_guest_policies_link;
                            RichTextView richTextView = (RichTextView) b.a(view, i);
                            if (richTextView != null) {
                                i = R.id.txt_credit_card;
                                TextView textView2 = (TextView) b.a(view, i);
                                if (textView2 != null) {
                                    return new DineUiPaymentInfoRecyclerItemBinding((LinearLayout) view, textView, imageView, linearLayout, linearLayout2, frameLayout, richTextView, textView2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiPaymentInfoRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiPaymentInfoRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_payment_info_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
