package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class LayoutAcceptInvitationLegalDisclaimerBinding implements a {
    public final View fadeView;
    private final RelativeLayout rootView;
    public final GlueTextView text;

    private LayoutAcceptInvitationLegalDisclaimerBinding(RelativeLayout relativeLayout, View view, GlueTextView glueTextView) {
        this.rootView = relativeLayout;
        this.fadeView = view;
        this.text = glueTextView;
    }

    public static LayoutAcceptInvitationLegalDisclaimerBinding bind(View view) {
        int i = R.id.fade_view;
        View viewA = b.a(view, i);
        if (viewA != null) {
            i = R.id.text;
            GlueTextView glueTextView = (GlueTextView) b.a(view, i);
            if (glueTextView != null) {
                return new LayoutAcceptInvitationLegalDisclaimerBinding((RelativeLayout) view, viewA, glueTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static LayoutAcceptInvitationLegalDisclaimerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutAcceptInvitationLegalDisclaimerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_accept_invitation_legal_disclaimer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
