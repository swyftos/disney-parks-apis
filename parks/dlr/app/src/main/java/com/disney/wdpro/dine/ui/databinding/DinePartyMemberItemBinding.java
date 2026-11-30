package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class DinePartyMemberItemBinding implements a {
    public final CircleImageView partyMemberAvatar;
    public final TextView partyMemberName;
    private final LinearLayout rootView;

    private DinePartyMemberItemBinding(LinearLayout linearLayout, CircleImageView circleImageView, TextView textView) {
        this.rootView = linearLayout;
        this.partyMemberAvatar = circleImageView;
        this.partyMemberName = textView;
    }

    public static DinePartyMemberItemBinding bind(View view) {
        int i = R.id.partyMemberAvatar;
        CircleImageView circleImageViewA = b.a(view, i);
        if (circleImageViewA != null) {
            i = R.id.partyMemberName;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new DinePartyMemberItemBinding((LinearLayout) view, circleImageViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static DinePartyMemberItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DinePartyMemberItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dine_party_member_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
