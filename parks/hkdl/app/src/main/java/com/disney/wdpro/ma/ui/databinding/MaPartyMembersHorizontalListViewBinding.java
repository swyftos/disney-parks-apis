package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.ui.R;
import s9.a;
import s9.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
public final class MaPartyMembersHorizontalListViewBinding implements a {
    public final RecyclerView partyMembersListRecyclerView;
    private final ConstraintLayout rootView;

    private MaPartyMembersHorizontalListViewBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.partyMembersListRecyclerView = recyclerView;
    }

    public static MaPartyMembersHorizontalListViewBinding bind(View view) {
        int i = R.id.partyMembersListRecyclerView;
        RecyclerView recyclerViewA = b.a(view, i);
        if (recyclerViewA != null) {
            return new MaPartyMembersHorizontalListViewBinding((ConstraintLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static MaPartyMembersHorizontalListViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static MaPartyMembersHorizontalListViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.ma_party_members_horizontal_list_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
