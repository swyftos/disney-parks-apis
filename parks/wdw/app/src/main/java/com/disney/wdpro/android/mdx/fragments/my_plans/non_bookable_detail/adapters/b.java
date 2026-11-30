package com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.adapters;

import android.content.Context;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.d;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.k;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.PartyMemberModel;
import com.disney.wdpro.android.mdx.views.anim.h;
import com.disney.wdpro.commons.adapter.g;
import com.google.common.base.u;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class b<T extends PartyMemberModel> extends d<T> {
    private static final int POSITION_SELECT_ALL = 0;
    private static final int POSITION_START_OF_SECTIONS = 1;
    protected final k unselectedPartyMembers;

    public b(Context context, d.a aVar, h hVar, LinearLayoutManager linearLayoutManager) {
        super(context, aVar, hVar, linearLayoutManager);
        this.unselectedPartyMembers = new k(context, this, 10049, PartyMemberModel.j(), F0(), F0(), false);
        ((d) this).delegateAdapters.k(10049, ((d) this).mdxPartyMemberSectionHeader);
    }

    protected void B0(PartyMemberModel partyMemberModel) {
        this.unselectedPartyMembers.j(partyMemberModel);
    }

    public void D0(PartyMemberModel partyMemberModel) {
        ((d) this).selectedPartyMembersSection.a(partyMemberModel);
        g(partyMemberModel);
    }

    public List<String> E0() {
        return g0.q(s0()).y(new com.google.common.base.k() { // from class: com.disney.wdpro.android.mdx.fragments.my_plans.non_bookable_detail.adapters.a
            public final Object apply(Object obj) {
                return ((PartyMemberModel) obj).g();
            }
        }).k(u.j()).u();
    }

    protected int F0() {
        return vk.k.change_party_title_unselected_section;
    }

    public void G0(List<PartyMemberModel> list, List<PartyMemberModel> list2) {
        ((d) this).selectedPartyMembersSection.h(list);
        this.unselectedPartyMembers.h(list2);
        updateList();
        ((d) this).viewTypesToAnimate.add(((d) this).selectedPartyMembersSection);
        notifyDataSetChanged();
        ((d) this).listener.j(true);
    }

    public boolean a() {
        return !((d) this).animator.isRunning();
    }

    public int f() {
        return this.unselectedPartyMembers.k();
    }

    protected void g0(PartyMemberModel partyMemberModel) {
        this.unselectedPartyMembers.c(partyMemberModel);
    }

    protected g getSectionByViewType(int i) {
        g sectionByViewType = super.getSectionByViewType(i);
        return sectionByViewType == null ? this.unselectedPartyMembers : sectionByViewType;
    }

    protected void h0(List<T> list) {
        this.unselectedPartyMembers.b(list);
    }

    protected List<T> j0() {
        ArrayList arrayListJ = q1.j(this.unselectedPartyMembers.f());
        this.unselectedPartyMembers.d();
        return arrayListJ;
    }

    protected List<T> k0() {
        return q1.j(this.unselectedPartyMembers.f());
    }

    protected int l0() {
        return vk.k.change_party_title_selected_section;
    }

    protected List<g> n0() {
        return q1.l(new g[]{((d) this).addAGuestViewType});
    }

    protected List<k> o0() {
        List<k> listO0 = super.o0();
        listO0.add(this.unselectedPartyMembers);
        return listO0;
    }

    protected int p0() {
        return 1;
    }

    protected k q0() {
        return this.unselectedPartyMembers;
    }

    protected int r0() {
        return 0;
    }

    protected int t0() {
        return vk.k.change_party_title_selected_section;
    }

    protected void updateList() {
        ((d) this).items.clear();
        ((d) this).items.add(((d) this).selectAllViewType);
        if (!((d) this).selectedPartyMembersSection.i()) {
            ((d) this).items.add(((d) this).selectedPartyMembersSection);
            ((d) this).items.addAll(((d) this).selectedPartyMembersSection.f());
        }
        if (!this.unselectedPartyMembers.i()) {
            ((d) this).items.add(this.unselectedPartyMembers);
            ((d) this).items.addAll(this.unselectedPartyMembers.f());
        }
        ((d) this).items.add(((d) this).addAGuestViewType);
    }
}
