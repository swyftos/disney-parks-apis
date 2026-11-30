package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.reservations_linking_ui.model.PartyMemberModel;
import com.google.common.base.u;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public class j<T extends PartyMemberModel> extends d<T> {
    private static final int POSITION_SELECT_ALL = 0;
    private static final int POSITION_START_OF_SECTIONS = 1;
    protected final q unselectedPartyMembers;

    class a implements com.google.common.base.k<PartyMemberModel, String> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(PartyMemberModel partyMemberModel) {
            return partyMemberModel.e();
        }
    }

    public j(Context context, d.InterfaceC0008d interfaceC0008d, com.disney.wdpro.reservations_linking_ui.view.anim.b bVar, LinearLayoutManager linearLayoutManager) {
        super(context, interfaceC0008d, bVar, linearLayoutManager);
        this.unselectedPartyMembers = new q(context, this, 6, PartyMemberModel.h(), C0(), C0(), false);
        this.delegateAdapters.k(6, this.partyMemberSectionHeader);
    }

    public void A0(PartyMemberModel partyMemberModel) {
        this.unselectedPartyMembers.a(partyMemberModel);
        g(partyMemberModel);
    }

    public List<String> B0() {
        return g0.q(q0()).y(new a()).k(u.j()).u();
    }

    protected int C0() {
        return s60.h.change_party_title_unselected_section;
    }

    public void D0(List<PartyMemberModel> list, List<PartyMemberModel> list2) {
        this.selectedPartyMembersSection.i(list);
        this.unselectedPartyMembers.i(list2);
        updateList();
        this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
        notifyDataSetChanged();
        this.listener.j(true);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.g.a
    public boolean a() {
        return !this.animator.isRunning();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected void e0(PartyMemberModel partyMemberModel) {
        this.unselectedPartyMembers.c(partyMemberModel);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.f.b
    public int f() {
        return this.unselectedPartyMembers.l();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected void f0(List<T> list) {
        this.unselectedPartyMembers.b(list);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected com.disney.wdpro.commons.adapter.g getSectionByViewType(int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = super.getSectionByViewType(i);
        return sectionByViewType == null ? this.unselectedPartyMembers : sectionByViewType;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected List<T> h0() {
        ArrayList arrayListJ = q1.j(this.unselectedPartyMembers.f());
        this.unselectedPartyMembers.d();
        return arrayListJ;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected List<T> i0() {
        return q1.j(this.unselectedPartyMembers.f());
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int j0() {
        return s60.h.change_party_title_selected_section;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected List<com.disney.wdpro.commons.adapter.g> l0() {
        return q1.l(new com.disney.wdpro.commons.adapter.g[]{this.addAGuestViewType});
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected List<q> m0() {
        List<q> listM0 = super.m0();
        listM0.add(this.unselectedPartyMembers);
        return listM0;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int n0() {
        return 1;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected q o0() {
        return this.unselectedPartyMembers;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int p0() {
        return 0;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected int r0() {
        return s60.h.change_party_title_selected_section;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected void updateList() {
        this.items.clear();
        this.items.add(this.selectAllViewType);
        if (!this.selectedPartyMembersSection.j()) {
            this.items.add(this.selectedPartyMembersSection);
            this.items.addAll(this.selectedPartyMembersSection.f());
        }
        if (!this.unselectedPartyMembers.j()) {
            this.items.add(this.unselectedPartyMembers);
            this.items.addAll(this.unselectedPartyMembers.f());
        }
        this.items.add(this.addAGuestViewType);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.d
    protected void w0(PartyMemberModel partyMemberModel) {
        this.unselectedPartyMembers.k(partyMemberModel);
    }

    public void z0(PartyMemberModel partyMemberModel) {
        this.selectedPartyMembersSection.a(partyMemberModel);
        g(partyMemberModel);
    }
}
