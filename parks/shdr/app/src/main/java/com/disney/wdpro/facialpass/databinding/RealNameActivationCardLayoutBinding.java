package com.disney.wdpro.facialpass.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facialpass.R;
import com.disney.wdpro.support.views.AvenirTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class RealNameActivationCardLayoutBinding implements ViewBinding {
    public final ImageView cardFootImageView;
    public final ImageView cardHeadImageView;
    public final TextView cardTitleTextView;
    public final TextView confirmationIdTextView;
    public final RelativeLayout layoutAnnualPassHeader;
    public final TextView passDateTextView;
    public final TextView passDetailTextView;
    public final TextView passIdCardTextView;
    public final AvenirTextView passThirdTitleTextView;
    public final TextView passUserNameTextView;
    public final AvenirTextView passUserSecondTitle;
    private final LinearLayout rootView;

    private RealNameActivationCardLayoutBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, TextView textView, TextView textView2, RelativeLayout relativeLayout, TextView textView3, TextView textView4, TextView textView5, AvenirTextView avenirTextView, TextView textView6, AvenirTextView avenirTextView2) {
        this.rootView = linearLayout;
        this.cardFootImageView = imageView;
        this.cardHeadImageView = imageView2;
        this.cardTitleTextView = textView;
        this.confirmationIdTextView = textView2;
        this.layoutAnnualPassHeader = relativeLayout;
        this.passDateTextView = textView3;
        this.passDetailTextView = textView4;
        this.passIdCardTextView = textView5;
        this.passThirdTitleTextView = avenirTextView;
        this.passUserNameTextView = textView6;
        this.passUserSecondTitle = avenirTextView2;
    }

    public static RealNameActivationCardLayoutBinding bind(View view) {
        int i = R.id.card_foot_image_view;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.card_head_image_view;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.card_title_text_view;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.confirmation_id_text_view;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.layout_annual_pass_header;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                        if (relativeLayout != null) {
                            i = R.id.pass_date_text_view;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.pass_detail_text_view;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.pass_id_card_text_view;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null) {
                                        i = R.id.pass_third_title_text_view;
                                        AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                                        if (avenirTextView != null) {
                                            i = R.id.pass_user_name_text_view;
                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView6 != null) {
                                                i = R.id.pass_user_second_title;
                                                AvenirTextView avenirTextView2 = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                                                if (avenirTextView2 != null) {
                                                    return new RealNameActivationCardLayoutBinding((LinearLayout) view, imageView, imageView2, textView, textView2, relativeLayout, textView3, textView4, textView5, avenirTextView, textView6, avenirTextView2);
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

    public static RealNameActivationCardLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RealNameActivationCardLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.real_name_activation_card_layout, viewGroup, false);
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
