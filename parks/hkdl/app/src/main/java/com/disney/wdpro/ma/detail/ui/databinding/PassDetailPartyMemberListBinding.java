package com.disney.wdpro.ma.detail.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class PassDetailPartyMemberListBinding implements a {
    public final ConstraintLayout partyContainer;
    public final TextView partyHeaderTextView;
    public final RecyclerView partyListRecyclerView;
    private final ConstraintLayout rootView;

    private PassDetailPartyMemberListBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.partyContainer = constraintLayout2;
        this.partyHeaderTextView = textView;
        this.partyListRecyclerView = recyclerView;
    }

    public static PassDetailPartyMemberListBinding bind(View view) {
        RecyclerView recyclerViewA;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.partyHeaderTextView;
        TextView textView = (TextView) b.a(view, i);
        if (textView == null || (recyclerViewA = b.a(view, (i = R.id.partyListRecyclerView))) == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        }
        return new PassDetailPartyMemberListBinding(constraintLayout, constraintLayout, textView, recyclerViewA);
    }

    public static PassDetailPartyMemberListBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PassDetailPartyMemberListBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pass_detail_party_member_list, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
