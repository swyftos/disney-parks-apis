package com.disney.wdpro.hybrid_framework.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.hybrid_framework.R;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FragmentTermsAndConditionsBinding implements ViewBinding {
    public final Button btnAcceptTermsAndCondition;
    public final RelativeLayout fpsReviewConfirmContainer;
    public final LinearLayout imgPulldownButton;
    public final RecyclerView multiTermsAndConditions;
    public final ImageView pullDownImage;
    private final RelativeLayout rootView;
    public final ScrollView scrollViewAcceptTermsAndCondition;
    public final LinearLayout termsAndConditionLayout;
    public final TextView textTermsAndCondition;
    public final TextView textTermsAndConditionTitle;

    private FragmentTermsAndConditionsBinding(RelativeLayout relativeLayout, Button button, RelativeLayout relativeLayout2, LinearLayout linearLayout, RecyclerView recyclerView, ImageView imageView, ScrollView scrollView, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = relativeLayout;
        this.btnAcceptTermsAndCondition = button;
        this.fpsReviewConfirmContainer = relativeLayout2;
        this.imgPulldownButton = linearLayout;
        this.multiTermsAndConditions = recyclerView;
        this.pullDownImage = imageView;
        this.scrollViewAcceptTermsAndCondition = scrollView;
        this.termsAndConditionLayout = linearLayout2;
        this.textTermsAndCondition = textView;
        this.textTermsAndConditionTitle = textView2;
    }

    public static FragmentTermsAndConditionsBinding bind(View view) {
        int i = R.id.btn_accept_terms_and_condition;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            RelativeLayout relativeLayout = (RelativeLayout) view;
            i = R.id.img_pulldown_button;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.multiTermsAndConditions;
                RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                if (recyclerView != null) {
                    i = R.id.pull_down_image;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.scroll_view_accept_terms_and_condition;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                        if (scrollView != null) {
                            i = R.id.termsAndConditionLayout;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                            if (linearLayout2 != null) {
                                i = R.id.text_terms_and_condition;
                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView != null) {
                                    i = R.id.text_terms_and_condition_title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        return new FragmentTermsAndConditionsBinding(relativeLayout, button, relativeLayout, linearLayout, recyclerView, imageView, scrollView, linearLayout2, textView, textView2);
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

    public static FragmentTermsAndConditionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTermsAndConditionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_terms_and_conditions, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
