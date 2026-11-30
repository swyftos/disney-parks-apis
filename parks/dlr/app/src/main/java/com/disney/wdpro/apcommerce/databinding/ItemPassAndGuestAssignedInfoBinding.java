package com.disney.wdpro.apcommerce.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.apcommerce.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ItemPassAndGuestAssignedInfoBinding implements a {
    public final LinearLayout ageGroupLayout;
    private final LinearLayout rootView;
    public final TextView textviewAllAssignedInfo;
    public final TextView textviewPassName;

    private ItemPassAndGuestAssignedInfoBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.ageGroupLayout = linearLayout2;
        this.textviewAllAssignedInfo = textView;
        this.textviewPassName = textView2;
    }

    public static ItemPassAndGuestAssignedInfoBinding bind(View view) {
        int i = R.id.age_group_layout;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.textview_all_assigned_info;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.textview_pass_name;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new ItemPassAndGuestAssignedInfoBinding((LinearLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ItemPassAndGuestAssignedInfoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemPassAndGuestAssignedInfoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_pass_and_guest_assigned_info, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
