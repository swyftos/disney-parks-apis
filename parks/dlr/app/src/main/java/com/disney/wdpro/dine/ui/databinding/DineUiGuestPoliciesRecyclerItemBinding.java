package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.view.linkhelper.RichTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DineUiGuestPoliciesRecyclerItemBinding implements a {
    public final CheckBox cbBookingGuestPolicies;
    private final LinearLayout rootView;
    public final RichTextView tvBookingGuestPoliciesLink;

    private DineUiGuestPoliciesRecyclerItemBinding(LinearLayout linearLayout, CheckBox checkBox, RichTextView richTextView) {
        this.rootView = linearLayout;
        this.cbBookingGuestPolicies = checkBox;
        this.tvBookingGuestPoliciesLink = richTextView;
    }

    public static DineUiGuestPoliciesRecyclerItemBinding bind(View view) {
        int i = R.id.cb_booking_guest_policies;
        CheckBox checkBox = (CheckBox) b.a(view, i);
        if (checkBox != null) {
            i = R.id.tv_booking_guest_policies_link;
            RichTextView richTextView = (RichTextView) b.a(view, i);
            if (richTextView != null) {
                return new DineUiGuestPoliciesRecyclerItemBinding((LinearLayout) view, checkBox, richTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DineUiGuestPoliciesRecyclerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DineUiGuestPoliciesRecyclerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_ui_guest_policies_recycler_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
