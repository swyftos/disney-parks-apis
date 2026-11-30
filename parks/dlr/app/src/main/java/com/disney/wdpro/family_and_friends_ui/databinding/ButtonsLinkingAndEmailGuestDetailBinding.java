package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ButtonsLinkingAndEmailGuestDetailBinding implements a {
    public final LinearLayout btnAddFriendByQr;
    public final TextView btnDetailRemoveIcon;
    public final GlueTextView btnDetailRemoveText;
    public final LinearLayout btnSendInvite;
    private final LinearLayout rootView;

    private ButtonsLinkingAndEmailGuestDetailBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, GlueTextView glueTextView, LinearLayout linearLayout3) {
        this.rootView = linearLayout;
        this.btnAddFriendByQr = linearLayout2;
        this.btnDetailRemoveIcon = textView;
        this.btnDetailRemoveText = glueTextView;
        this.btnSendInvite = linearLayout3;
    }

    public static ButtonsLinkingAndEmailGuestDetailBinding bind(View view) {
        int i = R.id.btn_add_friend_by_qr;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.btn_detail_remove_icon;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.btn_detail_remove_text;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    i = R.id.btn_send_invite;
                    LinearLayout linearLayout2 = (LinearLayout) b.a(view, i);
                    if (linearLayout2 != null) {
                        return new ButtonsLinkingAndEmailGuestDetailBinding((LinearLayout) view, linearLayout, textView, glueTextView, linearLayout2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonsLinkingAndEmailGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonsLinkingAndEmailGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.buttons_linking_and_email_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
