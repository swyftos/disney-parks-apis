package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class ButtonInviteToConnectBinding implements a {
    public final TextView btnSendInvite;
    private final LinearLayout rootView;

    private ButtonInviteToConnectBinding(LinearLayout linearLayout, TextView textView) {
        this.rootView = linearLayout;
        this.btnSendInvite = textView;
    }

    public static ButtonInviteToConnectBinding bind(View view) {
        int i = R.id.btn_send_invite;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            return new ButtonInviteToConnectBinding((LinearLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonInviteToConnectBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonInviteToConnectBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.button_invite_to_connect, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
