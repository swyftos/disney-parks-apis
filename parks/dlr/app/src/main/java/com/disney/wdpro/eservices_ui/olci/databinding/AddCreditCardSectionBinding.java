package com.disney.wdpro.eservices_ui.olci.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.support.widget.ExpandableView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class AddCreditCardSectionBinding implements a {
    public final AddCcDetailCreditCardSelectedBinding addCcCardDetails;
    public final ExpandableView addCcExpandableView;
    public final AppCompatTextView addCcHeaderText;
    public final AppCompatTextView addCcShortIntroductionText;
    public final FrameLayout dpayContainer;
    private final ConstraintLayout rootView;

    private AddCreditCardSectionBinding(ConstraintLayout constraintLayout, AddCcDetailCreditCardSelectedBinding addCcDetailCreditCardSelectedBinding, ExpandableView expandableView, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, FrameLayout frameLayout) {
        this.rootView = constraintLayout;
        this.addCcCardDetails = addCcDetailCreditCardSelectedBinding;
        this.addCcExpandableView = expandableView;
        this.addCcHeaderText = appCompatTextView;
        this.addCcShortIntroductionText = appCompatTextView2;
        this.dpayContainer = frameLayout;
    }

    public static AddCreditCardSectionBinding bind(View view) {
        AppCompatTextView appCompatTextViewA;
        AppCompatTextView appCompatTextViewA2;
        int i = R.id.add_cc_card_details;
        View viewA = b.a(view, i);
        if (viewA != null) {
            AddCcDetailCreditCardSelectedBinding addCcDetailCreditCardSelectedBindingBind = AddCcDetailCreditCardSelectedBinding.bind(viewA);
            i = R.id.add_cc_expandable_view;
            ExpandableView expandableViewA = b.a(view, i);
            if (expandableViewA != null && (appCompatTextViewA = b.a(view, (i = R.id.add_cc_header_text))) != null && (appCompatTextViewA2 = b.a(view, (i = R.id.add_cc_short_introduction_text))) != null) {
                i = R.id.dpay_container;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    return new AddCreditCardSectionBinding((ConstraintLayout) view, addCcDetailCreditCardSelectedBindingBind, expandableViewA, appCompatTextViewA, appCompatTextViewA2, frameLayout);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static AddCreditCardSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AddCreditCardSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.add_credit_card_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
