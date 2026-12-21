package com.disney.wdpro.ma.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.disney.wdpro.ma.ui.R$id;
import com.disney.wdpro.ma.ui.R$layout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class MaPartyMembersHorizontalListViewBinding implements ViewBinding {
    public final RecyclerView partyMembersListRecyclerView;
    private final ConstraintLayout rootView;

    private MaPartyMembersHorizontalListViewBinding(ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.partyMembersListRecyclerView = recyclerView;
    }

    public static MaPartyMembersHorizontalListViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R$layout.ma_party_members_horizontal_list_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static MaPartyMembersHorizontalListViewBinding bind(View view) {
        int i = R$id.partyMembersListRecyclerView;
        RecyclerView recyclerViewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (recyclerViewFindChildViewById != null) {
            return new MaPartyMembersHorizontalListViewBinding((ConstraintLayout) view, recyclerViewFindChildViewById);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
