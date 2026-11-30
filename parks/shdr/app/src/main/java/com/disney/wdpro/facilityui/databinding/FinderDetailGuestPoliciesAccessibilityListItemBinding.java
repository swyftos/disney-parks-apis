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
public final class FinderDetailGuestPoliciesAccessibilityListItemBinding implements ViewBinding {
    public final MaterialTextView finderDetailBulletText;
    public final TextView finderDetailGuestPoliciesIcon;
    private final LinearLayout rootView;

    private FinderDetailGuestPoliciesAccessibilityListItemBinding(LinearLayout linearLayout, MaterialTextView materialTextView, TextView textView) {
        this.rootView = linearLayout;
        this.finderDetailBulletText = materialTextView;
        this.finderDetailGuestPoliciesIcon = textView;
    }

    public static FinderDetailGuestPoliciesAccessibilityListItemBinding bind(View view) {
        int i = R.id.finder_detail_bullet_text;
        MaterialTextView materialTextView = (MaterialTextView) ViewBindings.findChildViewById(view, i);
        if (materialTextView != null) {
            i = R.id.finder_detail_guest_policies_icon;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                return new FinderDetailGuestPoliciesAccessibilityListItemBinding((LinearLayout) view, materialTextView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FinderDetailGuestPoliciesAccessibilityListItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FinderDetailGuestPoliciesAccessibilityListItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.finder_detail_guest_policies_accessibility_list_item, viewGroup, false);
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
