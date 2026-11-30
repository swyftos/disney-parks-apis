package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FamilyAndFriendFaqInviteBinding implements a {
    private final LinearLayout rootView;
    public final LinearLayout whatCanWeSeeOnInvite;

    private FamilyAndFriendFaqInviteBinding(LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.whatCanWeSeeOnInvite = linearLayout2;
    }

    public static FamilyAndFriendFaqInviteBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        LinearLayout linearLayout = (LinearLayout) view;
        return new FamilyAndFriendFaqInviteBinding(linearLayout, linearLayout);
    }

    public static FamilyAndFriendFaqInviteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FamilyAndFriendFaqInviteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.family_and_friend_faq_invite, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
