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
public final class ButtonAddFriendByQrGuestDetailBinding implements a {
    public final LinearLayout btnAddFriendByQr;
    private final LinearLayout rootView;
    public final TextView textviewQrCode;
    public final GlueTextView txtAddFriendByQrNotificationText;

    private ButtonAddFriendByQrGuestDetailBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, GlueTextView glueTextView) {
        this.rootView = linearLayout;
        this.btnAddFriendByQr = linearLayout2;
        this.textviewQrCode = textView;
        this.txtAddFriendByQrNotificationText = glueTextView;
    }

    public static ButtonAddFriendByQrGuestDetailBinding bind(View view) {
        int i = R.id.btn_add_friend_by_qr;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.textview_qr_code;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_add_friend_by_qr_notification_text;
                GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                if (glueTextView != null) {
                    return new ButtonAddFriendByQrGuestDetailBinding((LinearLayout) view, linearLayout, textView, glueTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static ButtonAddFriendByQrGuestDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ButtonAddFriendByQrGuestDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.button_add_friend_by_qr_guest_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
