package com.disney.wdpro.my_plans_ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.support.widget.CircleImageView;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class RowPartyMemberBinding implements a {
    public final CircleImageView partyMemberAvatar;
    public final TextView partyMemberName;
    private final LinearLayout rootView;

    private RowPartyMemberBinding(LinearLayout linearLayout, CircleImageView circleImageView, TextView textView) {
        this.rootView = linearLayout;
        this.partyMemberAvatar = circleImageView;
        this.partyMemberName = textView;
    }

    public static RowPartyMemberBinding bind(View view) {
        int i = R.id.partyMemberAvatar;
        CircleImageView circleImageViewA = b.a(view, i);
        if (circleImageViewA != null) {
            i = R.id.partyMemberName;
            TextView textView = (TextView) b.a(view, i);
            if (textView != null) {
                return new RowPartyMemberBinding((LinearLayout) view, circleImageViewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static RowPartyMemberBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RowPartyMemberBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.row_party_member, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public LinearLayout getRoot() {
        return this.rootView;
    }
}
