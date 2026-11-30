package com.disney.wdpro.ticketsandpasses.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public final class IncludePostPolicySectionBinding implements a {
    public final TextView barcodeBelowDescription;
    public final ImageView barcodeBelowPoliciesImage;
    public final FrameLayout barcodeBelowPoliciesImageFramelayout;
    public final LinearLayout barcodeBelowPoliciesLayoutGroup;
    public final TextView barcodeBelowPoliciesNumber;
    public final TextView barcodeBelowPoliciesResortPackageTv;
    public final LinearLayout mediaReadinessPostPolicyContainer;
    public final View policyBarcodeSeparator;
    private final LinearLayout rootView;
    public final View txtMrmPostPolicyTopSeparator;

    private IncludePostPolicySectionBinding(LinearLayout linearLayout, TextView textView, ImageView imageView, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView2, TextView textView3, LinearLayout linearLayout3, View view, View view2) {
        this.rootView = linearLayout;
        this.barcodeBelowDescription = textView;
        this.barcodeBelowPoliciesImage = imageView;
        this.barcodeBelowPoliciesImageFramelayout = frameLayout;
        this.barcodeBelowPoliciesLayoutGroup = linearLayout2;
        this.barcodeBelowPoliciesNumber = textView2;
        this.barcodeBelowPoliciesResortPackageTv = textView3;
        this.mediaReadinessPostPolicyContainer = linearLayout3;
        this.policyBarcodeSeparator = view;
        this.txtMrmPostPolicyTopSeparator = view2;
    }

    public static IncludePostPolicySectionBinding bind(View view) {
        View viewA;
        View viewA2;
        int i = R.id.barcode_below_description;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.barcode_below_policies_image;
            ImageView imageView = (ImageView) b.a(view, i);
            if (imageView != null) {
                i = R.id.barcode_below_policies_image_framelayout;
                FrameLayout frameLayout = (FrameLayout) b.a(view, i);
                if (frameLayout != null) {
                    i = R.id.barcode_below_policies_layout_group;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.barcode_below_policies_number;
                        TextView textView2 = (TextView) b.a(view, i);
                        if (textView2 != null) {
                            i = R.id.barcode_below_policies_resort_package_tv;
                            TextView textView3 = (TextView) b.a(view, i);
                            if (textView3 != null) {
                                i = R.id.media_readiness_post_policy_container;
                                LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                                if (linearLayout2 != null && (viewA = b.a(view, (i = R.id.policy_barcode_separator))) != null && (viewA2 = b.a(view, (i = R.id.txt_mrm_post_policy_top_separator))) != null) {
                                    return new IncludePostPolicySectionBinding((LinearLayout) view, textView, imageView, frameLayout, linearLayout, textView2, textView3, linearLayout2, viewA, viewA2);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static IncludePostPolicySectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static IncludePostPolicySectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.include_post_policy_section, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
