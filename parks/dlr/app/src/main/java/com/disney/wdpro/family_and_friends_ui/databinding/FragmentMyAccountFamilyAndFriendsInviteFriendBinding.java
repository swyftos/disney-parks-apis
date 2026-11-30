package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextEdit;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentMyAccountFamilyAndFriendsInviteFriendBinding implements a {
    public final GlueTextHyperionButton btnInvite;
    private final ScrollView rootView;
    public final GlueTextEdit txtEmail;
    public final GlueTextView txtSendInvitationTitle;

    private FragmentMyAccountFamilyAndFriendsInviteFriendBinding(ScrollView scrollView, GlueTextHyperionButton glueTextHyperionButton, GlueTextEdit glueTextEdit, GlueTextView glueTextView) {
        this.rootView = scrollView;
        this.btnInvite = glueTextHyperionButton;
        this.txtEmail = glueTextEdit;
        this.txtSendInvitationTitle = glueTextView;
    }

    public static FragmentMyAccountFamilyAndFriendsInviteFriendBinding bind(View view) {
        int i = R.id.btn_invite;
        GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
        if (glueTextHyperionButton != null) {
            i = R.id.txt_email;
            GlueTextEdit glueTextEdit = (GlueTextEdit) b.a(view, i);
            if (glueTextEdit != null) {
                i = R.id.txt_send_invitation_title;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    return new FragmentMyAccountFamilyAndFriendsInviteFriendBinding((ScrollView) view, glueTextHyperionButton, glueTextEdit, glueTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentMyAccountFamilyAndFriendsInviteFriendBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentMyAccountFamilyAndFriendsInviteFriendBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_my_account_family_and_friends_invite_friend, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
