package com.disney.wdpro.family_and_friends_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.ui.view.GlueTextView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FragmentAcceptInvitationLegalDescriptionBinding implements a {
    public final TextView allParks;
    public final TextView allParksIcon;
    public final TextView allParksTwo;
    public final LinearLayout layoutContainerInvitationDisclaimer;
    public final GlueTextView legalDisclaimer3Tv;
    private final ScrollView rootView;

    private FragmentAcceptInvitationLegalDescriptionBinding(ScrollView scrollView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, GlueTextView glueTextView) {
        this.rootView = scrollView;
        this.allParks = textView;
        this.allParksIcon = textView2;
        this.allParksTwo = textView3;
        this.layoutContainerInvitationDisclaimer = linearLayout;
        this.legalDisclaimer3Tv = glueTextView;
    }

    public static FragmentAcceptInvitationLegalDescriptionBinding bind(View view) {
        int i = R.id.all_parks;
        TextView textView = (TextView) b.a(view, i);
        if (textView != null) {
            i = R.id.all_parks_icon;
            TextView textView2 = (TextView) b.a(view, i);
            if (textView2 != null) {
                i = R.id.all_parks_two;
                TextView textView3 = (TextView) b.a(view, i);
                if (textView3 != null) {
                    i = R.id.layout_container_invitation_disclaimer;
                    LinearLayout linearLayout = (LinearLayout) b.a(view, i);
                    if (linearLayout != null) {
                        i = R.id.legal_disclaimer_3_tv;
                        GlueTextView glueTextView = (GlueTextView) b.a(view, i);
                        if (glueTextView != null) {
                            return new FragmentAcceptInvitationLegalDescriptionBinding((ScrollView) view, textView, textView2, textView3, linearLayout, glueTextView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentAcceptInvitationLegalDescriptionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentAcceptInvitationLegalDescriptionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_accept_invitation_legal_description, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ScrollView getRoot() {
        return this.rootView;
    }
}
