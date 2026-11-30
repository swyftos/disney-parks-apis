package com.disney.wdpro.dine.ui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.support.views.HyperionButton;
import z9.a;
import z9.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class FragmentDineSelectPartyBinding implements a {
    public final HyperionButton btnDinePartyMemberConfirm;
    public final RelativeLayout dineContainerSelectPartyLoading;
    public final RelativeLayout dineContainerSelectPartySavingParty;
    public final RecyclerView dineRvSelectParty;
    private final RelativeLayout rootView;
    public final TextView tvDineSelectPartyLoaderMsg;

    private FragmentDineSelectPartyBinding(RelativeLayout relativeLayout, HyperionButton hyperionButton, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, RecyclerView recyclerView, TextView textView) {
        this.rootView = relativeLayout;
        this.btnDinePartyMemberConfirm = hyperionButton;
        this.dineContainerSelectPartyLoading = relativeLayout2;
        this.dineContainerSelectPartySavingParty = relativeLayout3;
        this.dineRvSelectParty = recyclerView;
        this.tvDineSelectPartyLoaderMsg = textView;
    }

    public static FragmentDineSelectPartyBinding bind(View view) {
        RecyclerView recyclerViewA;
        int i = R.id.btn_dine_party_member_confirm;
        HyperionButton hyperionButtonA = b.a(view, i);
        if (hyperionButtonA != null) {
            i = R.id.dine_container_select_party_loading;
            RelativeLayout relativeLayout = (RelativeLayout) b.a(view, i);
            if (relativeLayout != null) {
                i = R.id.dine_container_select_party_saving_party;
                RelativeLayout relativeLayout2 = (RelativeLayout) b.a(view, i);
                if (relativeLayout2 != null && (recyclerViewA = b.a(view, (i = R.id.dine_rv_select_party))) != null) {
                    i = R.id.tv_dine_select_party_loader_msg;
                    TextView textView = (TextView) b.a(view, i);
                    if (textView != null) {
                        return new FragmentDineSelectPartyBinding((RelativeLayout) view, hyperionButtonA, relativeLayout, relativeLayout2, recyclerViewA, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static FragmentDineSelectPartyBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentDineSelectPartyBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_dine_select_party, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public RelativeLayout getRoot() {
        return this.rootView;
    }
}
