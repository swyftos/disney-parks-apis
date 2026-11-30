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
public final class SectionTxpInviteToSignInBinding implements a {
    public final LinearLayout btnInviteToSignIn;
    private final LinearLayout rootView;
    public final TextView txtInviteToSignIn;
    public final TextView txtInviteToSignInDescription;

    private SectionTxpInviteToSignInBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.btnInviteToSignIn = linearLayout2;
        this.txtInviteToSignIn = textView;
        this.txtInviteToSignInDescription = textView2;
    }

    public static SectionTxpInviteToSignInBinding bind(View view) {
        int i = R.id.btn_invite_to_sign_in;
        LinearLayout linearLayout = (LinearLayout) b.a(view, i);
        if (linearLayout != null) {
            i = R.id.txt_invite_to_sign_in;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                i = R.id.txt_invite_to_sign_in_description;
                TextView textView2 = (TextView) b.a(view, i);
                if (textView2 != null) {
                    return new SectionTxpInviteToSignInBinding((LinearLayout) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static SectionTxpInviteToSignInBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SectionTxpInviteToSignInBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.section_txp_invite_to_sign_in, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
