package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class FragmentApCommerceSalesReviewImportantDetailsBinding implements a {
    public final ItemReviewImportantDetailsCheckboxBinding reviewImportantDetailsCheckboxContainer;
    public final Button reviewImportantDetailsContinueBtn;
    public final LinearLayout reviewImportantDetailsHeader;
    public final LinearLayout reviewImportantDetailsPoliciesContainer;
    private final RelativeLayout rootView;
    public final TextView textviewReviewImportantDetailsDescription;

    private FragmentApCommerceSalesReviewImportantDetailsBinding(RelativeLayout relativeLayout, ItemReviewImportantDetailsCheckboxBinding itemReviewImportantDetailsCheckboxBinding, Button button, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView) {
        this.rootView = relativeLayout;
        this.reviewImportantDetailsCheckboxContainer = itemReviewImportantDetailsCheckboxBinding;
        this.reviewImportantDetailsContinueBtn = button;
        this.reviewImportantDetailsHeader = linearLayout;
        this.reviewImportantDetailsPoliciesContainer = linearLayout2;
        this.textviewReviewImportantDetailsDescription = textView;
    }

    public static FragmentApCommerceSalesReviewImportantDetailsBinding bind(View view) {
        int i = R.id.review_important_details_checkbox_container;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ItemReviewImportantDetailsCheckboxBinding itemReviewImportantDetailsCheckboxBindingBind = ItemReviewImportantDetailsCheckboxBinding.bind(viewA);
            i = R.id.review_important_details_continue_btn;
            Button button = (Button) b.a(view, i);
            if (button != null) {
                i = R.id.review_important_details_header;
                LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                if (linearLayout != null) {
                    i = R.id.review_important_details_policies_container;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.textview_review_important_details_description;
                        TextView textView = (TextView) b.a(view, i);
                        if (textView != null) {
                            return new FragmentApCommerceSalesReviewImportantDetailsBinding((RelativeLayout) view, itemReviewImportantDetailsCheckboxBindingBind, button, linearLayout, linearLayout2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentApCommerceSalesReviewImportantDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentApCommerceSalesReviewImportantDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_commerce_sales_review_important_details, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
