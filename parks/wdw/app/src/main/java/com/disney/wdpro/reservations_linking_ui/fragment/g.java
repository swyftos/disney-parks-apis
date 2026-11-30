package com.disney.wdpro.reservations_linking_ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.reservations_linking_ui.activity.AddAGuestActivity;
import com.disney.wdpro.reservations_linking_ui.model.PartyMemberModel;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.common.base.s;
import com.google.common.collect.t1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes26.dex */
public class g extends com.disney.wdpro.commons.f implements com.disney.wdpro.reservations_linking_ui.adapters.d.InterfaceC0008d, t60.a.InterfaceC0022a {
    private static final String ERROR_GENERAL_TAG = ", please ensure that your are using LinkDineChangePartyFragment.newInstance";
    private static final String KEY_MAX_DINE_SIZE = "max_dine_size";
    protected static final String KEY_NON_BOOKABLE = "Key_Non_Bookable";
    private b actions;
    private FrameLayout btnChangeParty;
    private com.disney.wdpro.reservations_linking_ui.model.c detailModel;
    private com.disney.wdpro.reservations_linking_ui.adapters.j friendSelectorAdapter;
    private boolean hasNewAddedGuest;
    private View loader;
    private int maxDineSize;
    private RecyclerView recyclerView;
    private Button savePartyCta;
    private com.disney.wdpro.support.sticky_header.m stickyHeadersItemDecoration;
    private String userXid;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            g.this.loader.setVisibility(0);
            g gVar = g.this;
            gVar.o0(gVar.btnChangeParty, false);
            g.this.q0();
        }
    }

    public interface b {
        void c(String str);

        void h(Fragment fragment);

        void n(List<String> list, boolean z);
    }

    private com.disney.wdpro.reservations_linking_ui.adapters.j m0(com.disney.wdpro.reservations_linking_ui.view.anim.b bVar, LinearLayoutManager linearLayoutManager) {
        return new v60.a(getContext(), this, bVar, linearLayoutManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(View view, boolean z) {
        if (z && !view.isShown()) {
            com.disney.wdpro.reservations_linking_ui.util.k.f(view, this.btnChangeParty.getHeight(), null, getResources().getInteger(s60.f.anim_speed_xxxfast));
        } else {
            if (z || !view.isShown()) {
                return;
            }
            com.disney.wdpro.reservations_linking_ui.util.k.c(view, 0, null, getResources().getInteger(s60.f.anim_speed_xxxfast));
        }
    }

    public static g p0(com.disney.wdpro.reservations_linking_ui.model.c cVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_NON_BOOKABLE, cVar);
        bundle.putInt(KEY_MAX_DINE_SIZE, i);
        g gVar = new g();
        gVar.setArguments(bundle);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("DineClaimSaveParty", new Map.Entry[]{t1.m("Diningres.partysize", String.valueOf(this.maxDineSize)), t1.m("Diningres.fnfsize", String.valueOf(this.friendSelectorAdapter.q0().size()))});
        this.actions.n(this.friendSelectorAdapter.B0(), this.hasNewAddedGuest);
    }

    private void r0(Profile profile) {
        if (this.maxDineSize == this.friendSelectorAdapter.q0().size()) {
            this.friendSelectorAdapter.A0(PartyMemberModel.p(profile, this.userXid));
        } else {
            this.friendSelectorAdapter.z0(PartyMemberModel.p(profile, this.userXid));
            this.recyclerView.smoothScrollToPosition(0);
        }
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d.InterfaceC0008d
    public void b() {
        this.actions.h(this);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d.InterfaceC0008d
    public void c() {
        boolean z = this.friendSelectorAdapter.q0().size() == this.maxDineSize;
        this.savePartyCta.setEnabled(z);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
        dVar.m(this.savePartyCta.getText().toString());
        if (!z) {
            dVar.i(s60.h.party_button_explanation);
        }
        this.savePartyCta.setContentDescription(dVar.toString());
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d.InterfaceC0008d
    public void j(boolean z) {
        o0(this.btnChangeParty, !this.friendSelectorAdapter.q0().isEmpty());
    }

    public void onActivityCreated(Bundle bundle) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(bundle);
        s.z(getArguments() != null, "Arguments can't be null , please ensure that your are using LinkDineChangePartyFragment.newInstance");
        s.z(getArguments().containsKey(KEY_NON_BOOKABLE), "Arguments must contains KEY_NON_BOOKABLE , please ensure that your are using LinkDineChangePartyFragment.newInstance");
        this.actions.c(com.disney.wdpro.commons.utils.m.a(getString(s60.h.change_party_snowball_title)));
        this.detailModel = (com.disney.wdpro.reservations_linking_ui.model.c) getArguments().getSerializable(KEY_NON_BOOKABLE);
        this.userXid = ((UserMinimumProfile) ((com.disney.wdpro.commons.f) this).authenticationManager.getUserData()).getXid();
        this.friendSelectorAdapter.D0(PartyMemberModel.a(this.detailModel.g(), this.userXid), PartyMemberModel.a(this.detailModel.b(), this.userXid));
        s.e(getArguments().containsKey(KEY_MAX_DINE_SIZE), "Please use LinkDineChangePartyFragment.newInstance() to initialize this fragment property");
        int i = getArguments().getInt(KEY_MAX_DINE_SIZE);
        this.maxDineSize = i;
        ((v60.a) this.friendSelectorAdapter).E0(i);
        ((com.disney.wdpro.commons.f) this).analyticsHelper.i("tools/dining/claim/updateparty", getClass().getSimpleName(), new Map.Entry[]{t1.m("Diningres.partysize", String.valueOf(this.maxDineSize)), t1.m("Diningres.fnfsize", String.valueOf(this.friendSelectorAdapter.q0().size()))});
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        Bundle extras;
        if (i != 1000 || i2 != -1 || (extras = intent.getExtras()) == null || extras.getSerializable(AddAGuestActivity.EXTRA_FRIEND) == null) {
            return;
        }
        this.hasNewAddedGuest = true;
        r0((Profile) extras.getSerializable(AddAGuestActivity.EXTRA_FRIEND));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        super.onAttach(context);
        s.z(context instanceof b, context.toString() + " must implement ChangePartyActions");
        this.actions = (b) context;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(s60.g.reservations_linking_fragment_change_party, viewGroup, false);
        this.btnChangeParty = (FrameLayout) viewInflate.findViewById(s60.e.container_btn_change_party_continue);
        this.recyclerView = viewInflate.findViewById(s60.e.scrollable_child);
        this.loader = viewInflate.findViewById(s60.e.loading_change_party);
        com.disney.wdpro.reservations_linking_ui.view.anim.b bVarH = com.disney.wdpro.reservations_linking_ui.util.k.h(getResources().getInteger(s60.f.anim_speed_medium), getResources().getInteger(s60.f.anim_speed_fast));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        com.disney.wdpro.reservations_linking_ui.adapters.j jVarM0 = m0(bVarH, linearLayoutManager);
        this.friendSelectorAdapter = jVarM0;
        this.stickyHeadersItemDecoration = new com.disney.wdpro.support.sticky_header.m(jVarM0);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.setItemAnimator(this.friendSelectorAdapter.k0());
        this.recyclerView.setAdapter(this.friendSelectorAdapter);
        this.recyclerView.addItemDecoration(this.stickyHeadersItemDecoration);
        Button button = (Button) viewInflate.findViewById(s60.e.btn_change_party_continue);
        this.savePartyCta = button;
        button.setText(com.disney.wdpro.commons.utils.m.a(getString(s60.h.link_dinning_save_party_cta)));
        this.savePartyCta.setOnClickListener(new a());
        return viewInflate;
    }

    @Override // t60.a.InterfaceC0022a
    public void t() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.e("Dismiss", new Map.Entry[0]);
    }
}
