package com.disney.wdpro.facilityui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.facilityui.R;
import com.google.android.material.textview.MaterialTextView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class FinderDetailGuestPoliciesDetailsBinding implements ViewBinding {
    public final LinearLayout finderDetailGuestPoliciesAccessibilityContainer;
    public final MaterialTextView finderDetailGuestPoliciesAccessibilityHeader;
    public final LinearLayout finderDetailGuestPoliciesContainer;
    public final MaterialTextView finderDetailGuestPoliciesHeader;
    public final LinearLayout finderDetailGuestPoliciesInterests;
    public final MaterialTextView finderDetailGuestPoliciesInterestsHeader;
    public final LinearLayout finderDetailHealthWarningContainer;
    public final TextView finderDetailHealthWarningText;
    public final TextView finderDetailHealthWarningTitle;
    private final LinearLayout rootView;

    private FinderDetailGuestPoliciesDetailsBinding(LinearLayout linearLayout, LinearLayout linearLayout2, MaterialTextView materialTextView, LinearLayout linearLayout3, MaterialTextView materialTextView2, LinearLayout linearLayout4, MaterialTextView materialTextView3, LinearLayout linearLayout5, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.finderDetailGuestPoliciesAccessibilityContainer = linearLayout2;
        this.finderDetailGuestPoliciesAccessibilityHeader = materialTextView;
        this.finderDetailGuestPoliciesContainer = linearLayout3;
        this.finderDetailGuestPoliciesHeader = materialTextView2;
        this.finderDetailGuestPoliciesInterests = linearLayout4;
        this.finderDetailGuestPoliciesInterestsHeader = materialTextView3;
        this.finderDetailHealthWarningContainer = linearLayout5;
        this.finderDetailHealthWarningText = textView;
        this.finderDetailHealthWarningTitle = textView2;
    }

    public static FinderDetailGuestPoliciesDetailsBinding bind(View view) {
        int i = R.id.finder_detail_guest_policies_accessibility_container;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.finder_detail_guest_policies_accessibility_header;
            MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
            if (materialTextView != null) {
                i = R.id.finder_detail_guest_policies_container;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout2 != null) {
                    i = R.id.finder_detail_guest_policies_header;
                    MaterialTextView materialTextView2 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                    if (materialTextView2 != null) {
                        i = R.id.finder_detail_guest_policies_interests;
                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout3 != null) {
                            i = R.id.finder_detail_guest_policies_interests_header;
                            MaterialTextView materialTextView3 = (MaterialTextView) ViewBindings.findChildViewById(view, i);
                            if (materialTextView3 != null) {
                                i = R.id.finder_detail_health_warning_container;
                                LinearLayout linearLayout4 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout4 != null) {
                                    i = R.id.finder_detail_health_warning_text;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView != null) {
                                        i = R.id.finder_detail_health_warning_title;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView2 != null) {
                                            return new FinderDetailGuestPoliciesDetailsBinding((LinearLayout) view, linearLayout, materialTextView, linearLayout2, materialTextView2, linearLayout3, materialTextView3, linearLayout4, textView, textView2);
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

    public static FinderDetailGuestPoliciesDetailsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailGuestPoliciesDetailsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_guest_policies_details, viewGroup, false);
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
