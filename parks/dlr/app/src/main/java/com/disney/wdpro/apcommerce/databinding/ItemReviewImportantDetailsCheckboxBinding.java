package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.commercecheckout.ui.views.RichTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemReviewImportantDetailsCheckboxBinding implements a {
    public final CheckBox checkboxReviewImportantDetails;
    public final LinearLayout reviewImportantDetailsCheckboxContainer;
    private final LinearLayout rootView;
    public final RichTextView textviewReviewImportantDetails;

    private ItemReviewImportantDetailsCheckboxBinding(LinearLayout linearLayout, CheckBox checkBox, LinearLayout linearLayout2, RichTextView richTextView) {
        this.rootView = linearLayout;
        this.checkboxReviewImportantDetails = checkBox;
        this.reviewImportantDetailsCheckboxContainer = linearLayout2;
        this.textviewReviewImportantDetails = richTextView;
    }

    public static ItemReviewImportantDetailsCheckboxBinding bind(View view) {
        int i = R.id.checkbox_review_important_details;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            int i2 = R.id.textview_review_important_details;
            RichTextView richTextViewA = b.a(view, i2);
            if (richTextViewA != null) {
                return new ItemReviewImportantDetailsCheckboxBinding(linearLayout, checkBox, linearLayout, richTextViewA);
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemReviewImportantDetailsCheckboxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemReviewImportantDetailsCheckboxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_review_important_details_checkbox, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
