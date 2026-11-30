package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextHyperionButton;
import com.disney.wdpro.support.input.FloatLabelTextField;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentSendInvitationBinding implements a {
    public final ItemRowGuestDetailBinding detailRowItem;
    public final TextView emailInvitationCaption;
    public final FloatLabelTextField guestEmail;
    private final RelativeLayout rootView;
    public final ScrollView scrollView;
    public final GlueTextHyperionButton submitInvitationBtn;

    private FragmentSendInvitationBinding(RelativeLayout relativeLayout, ItemRowGuestDetailBinding itemRowGuestDetailBinding, TextView textView, FloatLabelTextField floatLabelTextField, ScrollView scrollView, GlueTextHyperionButton glueTextHyperionButton) {
        this.rootView = relativeLayout;
        this.detailRowItem = itemRowGuestDetailBinding;
        this.emailInvitationCaption = textView;
        this.guestEmail = floatLabelTextField;
        this.scrollView = scrollView;
        this.submitInvitationBtn = glueTextHyperionButton;
    }

    public static FragmentSendInvitationBinding bind(View view) {
        FloatLabelTextField floatLabelTextFieldA;
        int i = R.id.detail_row_item;
        View viewA = b.a(view, i);
        if (viewA != null) {
            ItemRowGuestDetailBinding itemRowGuestDetailBindingBind = ItemRowGuestDetailBinding.bind(viewA);
            i = R.id.email_invitation_caption;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null && (floatLabelTextFieldA = b.a(view, (i = R.id.guest_email))) != null) {
                i = R.id.scroll_view;
                ScrollView scrollView = (ScrollView) b.a(view, i);
                if (scrollView != null) {
                    i = R.id.submit_invitation_btn;
                    GlueTextHyperionButton glueTextHyperionButton = (GlueTextHyperionButton) b.a(view, i);
                    if (glueTextHyperionButton != null) {
                        return new FragmentSendInvitationBinding((RelativeLayout) view, itemRowGuestDetailBindingBind, textView, floatLabelTextFieldA, scrollView, glueTextHyperionButton);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentSendInvitationBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentSendInvitationBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_send_invitation, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
