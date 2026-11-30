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
import com.disney.wdpro.facilityui.views.PriceView;
import com.disney.wdpro.support.views.AvenirTextView;
import com.disney.wdpro.support.views.FontTextView;
import com.disney.wdpro.support.widget.CircleImageView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class PromotionListItemBinding implements ViewBinding {
    public final TextView availableDescritionTextview;
    public final FontTextView availableIconTextview;
    public final RelativeLayout availableSurplusShortageLinearlayout;
    public final LinearLayout containerLinearlayout;
    public final TextView contentTextview;
    public final CircleImageView iconCircleImageview;
    public final TextView limitTextview;
    public final PriceView priceView;
    private final LinearLayout rootView;
    public final AvenirTextView startFromAvenirTextview;
    public final FontTextView unavailableIconTextview;
    public final TextView unavailablePromptContentTextview;
    public final RelativeLayout unavailableSurplusShortageLinearlayout;

    private PromotionListItemBinding(LinearLayout linearLayout, TextView textView, FontTextView fontTextView, RelativeLayout relativeLayout, LinearLayout linearLayout2, TextView textView2, CircleImageView circleImageView, TextView textView3, PriceView priceView, AvenirTextView avenirTextView, FontTextView fontTextView2, TextView textView4, RelativeLayout relativeLayout2) {
        this.rootView = linearLayout;
        this.availableDescritionTextview = textView;
        this.availableIconTextview = fontTextView;
        this.availableSurplusShortageLinearlayout = relativeLayout;
        this.containerLinearlayout = linearLayout2;
        this.contentTextview = textView2;
        this.iconCircleImageview = circleImageView;
        this.limitTextview = textView3;
        this.priceView = priceView;
        this.startFromAvenirTextview = avenirTextView;
        this.unavailableIconTextview = fontTextView2;
        this.unavailablePromptContentTextview = textView4;
        this.unavailableSurplusShortageLinearlayout = relativeLayout2;
    }

    public static PromotionListItemBinding bind(View view) {
        int i = R.id.available_descrition_textview;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.available_icon_textview;
            FontTextView fontTextView = (FontTextView) ViewBindings.findChildViewById(view, i);
            if (fontTextView != null) {
                i = R.id.available_surplus_shortage_linearlayout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null) {
                    LinearLayout linearLayout = (LinearLayout) view;
                    i = R.id.content_textview;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.icon_circle_imageview;
                        CircleImageView circleImageView = (CircleImageView) ViewBindings.findChildViewById(view, i);
                        if (circleImageView != null) {
                            i = R.id.limit_textview;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.price_view;
                                PriceView priceView = (PriceView) ViewBindings.findChildViewById(view, i);
                                if (priceView != null) {
                                    i = R.id.start_from_avenir_textview;
                                    AvenirTextView avenirTextView = (AvenirTextView) ViewBindings.findChildViewById(view, i);
                                    if (avenirTextView != null) {
                                        i = R.id.unavailable_icon_textview;
                                        FontTextView fontTextView2 = (FontTextView) ViewBindings.findChildViewById(view, i);
                                        if (fontTextView2 != null) {
                                            i = R.id.unavailable_prompt_content_textview;
                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView4 != null) {
                                                i = R.id.unavailable_surplus_shortage_linearlayout;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                                if (relativeLayout2 != null) {
                                                    return new PromotionListItemBinding(linearLayout, textView, fontTextView, relativeLayout, linearLayout, textView2, circleImageView, textView3, priceView, avenirTextView, fontTextView2, textView4, relativeLayout2);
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

    public static PromotionListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PromotionListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.promotion_list_item, viewGroup, false);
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
