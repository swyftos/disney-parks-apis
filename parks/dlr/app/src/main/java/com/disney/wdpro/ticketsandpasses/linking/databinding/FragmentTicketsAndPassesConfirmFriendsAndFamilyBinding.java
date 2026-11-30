package com.disney.wdpro.ticketsandpasses.linking.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.ticketsandpasses.linking.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding implements a {
    public final FrameLayout assignTicketFragment;
    public final TextView entitlementIcon;
    private final LinearLayout rootView;
    public final TextView txtConfirmFriendsAndFamilyTitle;

    private FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding(LinearLayout linearLayout, FrameLayout frameLayout, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.assignTicketFragment = frameLayout;
        this.entitlementIcon = textView;
        this.txtConfirmFriendsAndFamilyTitle = textView2;
    }

    public static FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding bind(View view) {
        int i = R.id.assign_ticket_fragment;
        FrameLayout frameLayout = (FrameLayout) b.a(view, i);
        if (frameLayout != null) {
            i = R.id.entitlement_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_confirm_friends_and_family_title;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding((LinearLayout) view, frameLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentTicketsAndPassesConfirmFriendsAndFamilyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_tickets_and_passes_confirm_friends_and_family, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
