package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentMyAccountFamilyAndFriendsInviteFaqBinding implements a {
    public final GlueTextView familyAndFriendsInviteFaqText;
    private final LinearLayout rootView;

    private FragmentMyAccountFamilyAndFriendsInviteFaqBinding(LinearLayout linearLayout, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.familyAndFriendsInviteFaqText = glueTextView;
    }

    public static FragmentMyAccountFamilyAndFriendsInviteFaqBinding bind(View view) {
        int i = R.id.family_and_friends_invite_faq_text;
        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
        if (glueTextView != null) {
            return new FragmentMyAccountFamilyAndFriendsInviteFaqBinding((LinearLayout) view, glueTextView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMyAccountFamilyAndFriendsInviteFaqBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyAccountFamilyAndFriendsInviteFaqBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_my_account_family_and_friends_invite_faq, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
