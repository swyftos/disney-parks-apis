package com.disney.wdpro.reservations_linking_ui.adapters;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.m1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.reservations_linking_ui.model.PartyMemberModel;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes26.dex */
public abstract class d<T extends PartyMemberModel> extends RecyclerView.h<com.disney.wdpro.reservations_linking_ui.view.anim.a> implements com.disney.wdpro.support.sticky_header.l<com.disney.wdpro.reservations_linking_ui.view.anim.a>, f.b<PartyMemberModel>, g.a, t.a, com.disney.wdpro.reservations_linking_ui.adapters.a.InterfaceC0005a {
    protected static final int BASE_DELEGATE_ADAPTER_CAPACITY = 4;
    private static final int NO_ITEMS = 0;
    protected static final int NO_STICKY_HEADER = -1;
    protected static final int SECTION_WITH_ONE_ELEMENT_SIZE = 2;
    private static final String SELECT_ALL_CHECKED = "SELECT_ALL_CHECKED";
    private final AccessibilityManager accessibilityManager;
    protected final com.disney.wdpro.commons.adapter.g addAGuestViewType;
    protected final com.disney.wdpro.reservations_linking_ui.view.anim.b animator;
    private final Context context;
    protected final m1<com.disney.wdpro.commons.adapter.c> delegateAdapters;
    protected final List<com.disney.wdpro.commons.adapter.g> items = q1.i();
    protected final LinearLayoutManager layoutManager;
    protected final InterfaceC0008d listener;
    private final int nextHeaderOffset;
    protected final r partyMemberSectionHeader;
    protected final g.c selectAllViewType;
    protected final q selectedPartyMembersSection;
    protected final List<com.disney.wdpro.commons.adapter.g> viewTypesToAnimate;

    class a implements com.disney.wdpro.commons.adapter.g {
        a() {
        }

        public int getViewType() {
            return d.BASE_DELEGATE_ADAPTER_CAPACITY;
        }
    }

    class b implements com.disney.wdpro.reservations_linking_ui.view.anim.b.l {
        final /* synthetic */ int val$selectedCount;

        b(int i) {
            this.val$selectedCount = i;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.view.anim.b.l
        public void animationsFinished() {
            d.this.x0(this.val$selectedCount);
        }
    }

    class c implements com.disney.wdpro.reservations_linking_ui.view.anim.b.l {
        final /* synthetic */ List val$unSelectedMembers;

        c(List list) {
            this.val$unSelectedMembers = list;
        }

        @Override // com.disney.wdpro.reservations_linking_ui.view.anim.b.l
        public void animationsFinished() {
            d.this.g0(this.val$unSelectedMembers);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.adapters.d$d, reason: collision with other inner class name */
    public interface InterfaceC0008d {
        void b();

        void c();

        void j(boolean z);
    }

    public d(Context context, InterfaceC0008d interfaceC0008d, com.disney.wdpro.reservations_linking_ui.view.anim.b bVar, LinearLayoutManager linearLayoutManager) {
        this.animator = bVar;
        this.layoutManager = linearLayoutManager;
        this.context = context;
        Resources resources = context.getResources();
        g.c cVar = new g.c();
        this.selectAllViewType = cVar;
        this.addAGuestViewType = new a();
        r rVar = new r();
        this.partyMemberSectionHeader = rVar;
        m1<com.disney.wdpro.commons.adapter.c> m1Var = new m1<>(BASE_DELEGATE_ADAPTER_CAPACITY);
        this.delegateAdapters = m1Var;
        m1Var.k(1, new f(context, this));
        m1Var.k(3, new g(cVar.a(), this));
        m1Var.k(BASE_DELEGATE_ADAPTER_CAPACITY, new com.disney.wdpro.reservations_linking_ui.adapters.a(this));
        m1Var.k(5, rVar);
        this.selectedPartyMembersSection = new q(context, this, 5, PartyMemberModel.h(), r0(), j0(), true);
        this.listener = interfaceC0008d;
        this.viewTypesToAnimate = q1.i();
        this.nextHeaderOffset = resources.getDimensionPixelOffset(s60.c.shadow_height) + resources.getDimensionPixelOffset(s60.c.hr_height);
        this.accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g0(List<T> list) {
        notifyItemChanged(p0());
        f0(list);
        updateList();
        q qVarO0 = o0();
        List<com.disney.wdpro.commons.adapter.g> listL0 = l0();
        this.viewTypesToAnimate.add(qVarO0);
        this.viewTypesToAnimate.addAll(qVarO0.f());
        this.viewTypesToAnimate.addAll(listL0);
        notifyItemRangeInserted(n0(), qVarO0.f().size() + 1 + listL0.size());
        this.listener.j(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0(int i) {
        notifyItemChanged(p0());
        List<T> listH0 = h0();
        this.selectedPartyMembersSection.b(listH0);
        updateList();
        this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
        if (i == 0) {
            notifyItemInserted(this.items.indexOf(this.selectedPartyMembersSection));
            List<com.disney.wdpro.commons.adapter.g> listL0 = l0();
            this.viewTypesToAnimate.addAll(listL0);
            Iterator<com.disney.wdpro.commons.adapter.g> it = listL0.iterator();
            while (it.hasNext()) {
                notifyItemInserted(this.items.indexOf(it.next()));
            }
        } else {
            notifyItemChanged(this.items.indexOf(this.selectedPartyMembersSection));
        }
        this.viewTypesToAnimate.addAll(listH0);
        Iterator<T> it2 = listH0.iterator();
        while (it2.hasNext()) {
            notifyItemInserted(this.items.indexOf(it2.next()));
        }
        this.listener.j(true);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.f.b
    public boolean E(PartyMemberModel partyMemberModel) {
        return this.selectedPartyMembersSection.e(partyMemberModel);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.t.a
    public void F(t tVar) {
        updateList();
        notifyItemRangeInserted(this.items.indexOf(tVar), 2);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.f.b
    public int H(PartyMemberModel partyMemberModel) {
        return i0().indexOf(partyMemberModel);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.t.a
    public void I(t tVar) {
        int iIndexOf = this.items.indexOf(tVar);
        updateList();
        notifyItemRangeRemoved(iIndexOf, 2);
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.a.InterfaceC0005a
    public void b() {
        this.listener.b();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.g.a
    public void d(boolean z) {
        String strA;
        this.selectAllViewType.b(z);
        int iL = this.selectedPartyMembersSection.l();
        if (z) {
            strA = com.disney.wdpro.commons.utils.m.a(this.context.getString(s60.h.accessibility_choose_party_adding_all_member));
            int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
            q qVarO0 = o0();
            int iIndexOf = this.items.indexOf(qVarO0);
            boolean z2 = iIndexOf >= iFindFirstVisibleItemPosition && iIndexOf <= iFindLastVisibleItemPosition;
            if (z2) {
                this.animator.q(new b(iL));
            }
            this.viewTypesToAnimate.add(qVarO0);
            this.viewTypesToAnimate.addAll(qVarO0.f());
            this.items.remove(qVarO0);
            this.items.removeAll(qVarO0.f());
            List<com.disney.wdpro.commons.adapter.g> listL0 = l0();
            if (iL != 0 || listL0.isEmpty()) {
                notifyItemRangeRemoved(iIndexOf, qVarO0.f().size() + 1);
            } else {
                this.viewTypesToAnimate.addAll(listL0);
                this.items.removeAll(listL0);
                notifyItemRangeRemoved(iIndexOf, qVarO0.f().size() + 1 + listL0.size());
            }
            if (!z2) {
                x0(iL);
            }
            this.listener.c();
        } else {
            strA = com.disney.wdpro.commons.utils.m.a(this.context.getString(s60.h.accessibility_choose_party_removing_all_member));
            if (iL > 0) {
                ArrayList arrayListJ = q1.j(this.selectedPartyMembersSection.f());
                this.animator.q(new c(arrayListJ));
                List<com.disney.wdpro.commons.adapter.g> listL1 = l0();
                this.viewTypesToAnimate.addAll(listL1);
                this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
                this.viewTypesToAnimate.addAll(this.selectedPartyMembersSection.f());
                int iIndexOf2 = this.items.indexOf(this.selectedPartyMembersSection);
                this.items.remove(this.selectedPartyMembersSection);
                this.items.removeAll(this.selectedPartyMembersSection.f());
                this.items.removeAll(listL1);
                this.selectedPartyMembersSection.d();
                notifyItemRangeRemoved(iIndexOf2, arrayListJ.size() + 1 + listL1.size());
                this.listener.c();
            }
        }
        y0(strA);
    }

    protected void d0(T t, boolean z) {
        this.viewTypesToAnimate.add(t);
        if (z) {
            this.selectedPartyMembersSection.c(t);
        } else {
            e0(t);
        }
        this.listener.j(false);
        this.listener.c();
        this.selectAllViewType.b(i0().isEmpty());
        notifyItemChanged(this.items.indexOf(this.selectAllViewType));
        if (this.selectedPartyMembersSection.j()) {
            return;
        }
        this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
        notifyItemChanged(this.items.indexOf(this.selectedPartyMembersSection));
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.t.a
    public void e(com.disney.wdpro.commons.adapter.g gVar) {
        int iIndexOf = this.items.indexOf(gVar);
        updateList();
        notifyItemRemoved(iIndexOf);
    }

    protected abstract void e0(T t);

    protected abstract void f0(List<T> list);

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.t.a
    public void g(com.disney.wdpro.commons.adapter.g gVar) {
        updateList();
        notifyItemInserted(this.items.indexOf(gVar));
    }

    public int getHeaderType(int i) {
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(i);
        if (!(gVar instanceof PartyMemberModel)) {
            if (gVar instanceof q) {
                return gVar.getViewType();
            }
            return -1;
        }
        com.google.common.base.p pVarP = g0.q(m0()).p(q.q((PartyMemberModel) gVar));
        if (pVarP.d()) {
            return ((q) pVarP.c()).getViewType();
        }
        return -1;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int i) {
        return this.items.get(i).getViewType();
    }

    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
    }

    protected com.disney.wdpro.commons.adapter.g getSectionByViewType(int i) {
        if (i == 5) {
            return this.selectedPartyMembersSection;
        }
        return null;
    }

    protected abstract List<T> h0();

    protected abstract List<T> i0();

    public boolean isHeader(int i) {
        return this.items.get(i) instanceof q;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.f.b
    public int j() {
        return this.selectedPartyMembersSection.l();
    }

    protected abstract int j0();

    public com.disney.wdpro.reservations_linking_ui.view.anim.b k0() {
        return this.animator;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.f.b
    public void l(PartyMemberModel partyMemberModel) {
        String strA;
        boolean zE = E(partyMemberModel);
        boolean z = !zE;
        if (zE) {
            this.selectedPartyMembersSection.k(partyMemberModel);
            strA = com.disney.wdpro.commons.utils.m.a(this.context.getString(s60.h.accessibility_choose_party_removing_member));
        } else {
            w0(partyMemberModel);
            strA = com.disney.wdpro.commons.utils.m.a(this.context.getString(s60.h.accessibility_choose_party_adding_member));
        }
        d0(partyMemberModel, z);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        dVar.f(strA).f(com.disney.wdpro.reservations_linking_ui.util.f.b(partyMemberModel.c().trim(), partyMemberModel.f().trim()));
        y0(dVar.toString());
    }

    protected abstract List<com.disney.wdpro.commons.adapter.g> l0();

    protected List<q> m0() {
        return q1.l(new q[]{this.selectedPartyMembersSection});
    }

    protected abstract int n0();

    protected abstract q o0();

    protected abstract int p0();

    public List<T> q0() {
        return (List<T>) this.selectedPartyMembersSection.f();
    }

    @Override // com.disney.wdpro.reservations_linking_ui.adapters.f.b
    public int r(PartyMemberModel partyMemberModel) {
        return this.selectedPartyMembersSection.h(partyMemberModel);
    }

    protected abstract int r0();

    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public void onBindHeaderViewHolder(com.disney.wdpro.reservations_linking_ui.view.anim.a aVar, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(sectionByViewType.getViewType())).onBindViewHolder(aVar, sectionByViewType);
        }
    }

    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(com.disney.wdpro.reservations_linking_ui.view.anim.a aVar, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.support.sticky_header.f) this.delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(aVar, sectionByViewType);
        }
    }

    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(com.disney.wdpro.reservations_linking_ui.view.anim.a aVar, int i) {
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(i);
        boolean zContains = this.viewTypesToAnimate.contains(gVar);
        aVar.setAnimate(zContains);
        ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(gVar.getViewType())).onBindViewHolder(aVar, gVar);
        if (zContains) {
            this.viewTypesToAnimate.remove(gVar);
        }
    }

    protected abstract void updateList();

    /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.reservations_linking_ui.view.anim.a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return (com.disney.wdpro.reservations_linking_ui.view.anim.a) ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(i)).onCreateViewHolder(viewGroup);
    }

    protected abstract void w0(T t);

    protected void y0(String str) {
        if (this.accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.getText().add(str);
            accessibilityEventObtain.setPackageName(this.context.getPackageName());
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }
}
