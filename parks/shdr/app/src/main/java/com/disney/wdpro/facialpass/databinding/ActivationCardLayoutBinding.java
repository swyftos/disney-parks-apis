package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.support.views.AvenirTextView;
import com.disney.wdpro.support.widget.AutofitTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ActivationCardLayoutBinding implements ViewBinding {
    public final TextView activationGuestNameTextview;
    public final TextView activationIdcardEndTextview;
    public final AutofitTextView activationPassTypeTextview;
    public final AvenirTextView activationTicketIdTextview;
    public final AutofitTextView activationValidDateTextview;
    public final ImageView cardFootImageView;
    public final ImageView cardHeadImageView;
    public final LinearLayout cardLayout;
    public final CardView cardView;
    public final LinearLayout layoutAnnualPassHeader;
    public final FrameLayout passFrameLayout;
    private final CardView rootView;

    private ActivationCardLayoutBinding(CardView cardView, TextView textView, TextView textView2, AutofitTextView autofitTextView, AvenirTextView avenirTextView, AutofitTextView autofitTextView2, ImageView imageView, ImageView imageView2, LinearLayout linearLayout, CardView cardView2, LinearLayout linearLayout2, FrameLayout frameLayout) {
        this.rootView = cardView;
        this.activationGuestNameTextview = textView;
        this.activationIdcardEndTextview = textView2;
        this.activationPassTypeTextview = autofitTextView;
        this.activationTicketIdTextview = avenirTextView;
        this.activationValidDateTextview = autofitTextView2;
        this.cardFootImageView = imageView;
        this.cardHeadImageView = imageView2;
        this.cardLayout = linearLayout;
        this.cardView = cardView2;
        this.layoutAnnualPassHeader = linearLayout2;
        this.passFrameLayout = frameLayout;
    }

    public static ActivationCardLayoutBinding bind(View view) {
        int i = R.id.activation_guest_name_textview;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.activation_idcard_end_textview;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.activation_pass_type_textview;
                AutofitTextView autofitTextView = (AutofitTextView) ViewBindings.findChildViewById(view, i);
                if (autofitTextView != null) {
                    i = R.id.activation_ticket_id_textview;
                    AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                    if (avenirTextView != null) {
                        i = R.id.activation_valid_date_textview;
                        AutofitTextView autofitTextView2 = (AutofitTextView) ViewBindings.findChildViewById(view, i);
                        if (autofitTextView2 != null) {
                            i = R.id.cardFootImageView;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.cardHeadImageView;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.card_layout;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        CardView cardView = (CardView) view;
                                        i = R.id.layout_annual_pass_header;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.pass_frame_layout;
                                            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                            if (frameLayout != null) {
                                                return new ActivationCardLayoutBinding(cardView, textView, textView2, autofitTextView, avenirTextView, autofitTextView2, imageView, imageView2, linearLayout, cardView, linearLayout2, frameLayout);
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

    public static ActivationCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivationCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activation_card_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }
}
