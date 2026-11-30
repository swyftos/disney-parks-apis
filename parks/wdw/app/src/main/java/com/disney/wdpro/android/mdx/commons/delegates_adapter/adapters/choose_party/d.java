package com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.m1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.PartyMemberModel;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.support.sticky_header.l;
import com.google.common.base.p;
import com.google.common.collect.g0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes32.dex */
public abstract class d<T extends PartyMemberModel> extends RecyclerView.h<com.disney.wdpro.android.mdx.views.anim.a> implements l<com.disney.wdpro.android.mdx.views.anim.a>, f.b<PartyMemberModel>, g.a, com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c.a, com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.c.b {
    protected static final int BASE_DELEGATE_ADAPTER_CAPACITY = 5;
    private static final int NO_ITEMS = 0;
    protected static final int NO_STICKY_HEADER = -1;
    protected static final int SECTION_WITH_ONE_ELEMENT_SIZE = 2;
    private static final String SELECT_ALL_CHECKED = "SELECT_ALL_CHECKED";
    private final AccessibilityManager accessibilityManager;
    protected final com.disney.wdpro.commons.adapter.g addAGuestViewType;
    protected final com.disney.wdpro.android.mdx.views.anim.h animator;
    private final Context context;
    protected final m1<com.disney.wdpro.commons.adapter.c> delegateAdapters;
    protected final List<com.disney.wdpro.commons.adapter.g> items = q1.i();
    protected final LinearLayoutManager layoutManager;
    protected final a listener;
    private final com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b loadingViewType;
    protected final i mdxPartyMemberSectionHeader;
    private final int nextHeaderOffset;
    protected final g.c selectAllViewType;
    protected final k selectedPartyMembersSection;
    protected final List<com.disney.wdpro.commons.adapter.g> viewTypesToAnimate;

    public interface a {
        void b();

        void c();

        void j(boolean z);
    }

    public d(Context context, a aVar, com.disney.wdpro.android.mdx.views.anim.h hVar, LinearLayoutManager linearLayoutManager) {
        this.animator = hVar;
        this.layoutManager = linearLayoutManager;
        this.context = context;
        Resources resources = context.getResources();
        g.c cVar = new g.c();
        this.selectAllViewType = cVar;
        this.addAGuestViewType = new com.disney.wdpro.commons.adapter.g() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.a
            public final int getViewType() {
                return d.d0();
            }
        };
        i iVar = new i();
        this.mdxPartyMemberSectionHeader = iVar;
        m1<com.disney.wdpro.commons.adapter.c> m1Var = new m1<>(5);
        this.delegateAdapters = m1Var;
        m1Var.k(PartyMemberModel.VIEW_TYPE, new f(context, this, hVar));
        m1Var.k(10044, new g(cVar.a(), this, false));
        m1Var.k(10045, new com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.c(this));
        m1Var.k(10046, iVar);
        this.selectedPartyMembersSection = new k(context, this, 10046, PartyMemberModel.j(), t0(), l0(), u0());
        this.listener = aVar;
        this.viewTypesToAnimate = q1.i();
        this.nextHeaderOffset = resources.getDimensionPixelOffset(vk.d.shadow_height) + resources.getDimensionPixelOffset(vk.d.hr_height);
        com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b bVar = new com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.a.b();
        this.loadingViewType = bVar;
        bVar.a(m.a(context.getString(vk.k.choose_party_loading)));
        this.accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public void v0(int i) {
        notifyItemChanged(r0());
        List<T> listJ0 = j0();
        this.selectedPartyMembersSection.b(listJ0);
        updateList();
        this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
        if (i == 0) {
            notifyItemInserted(this.items.indexOf(this.selectedPartyMembersSection));
            List<com.disney.wdpro.commons.adapter.g> listN0 = n0();
            this.viewTypesToAnimate.addAll(listN0);
            Iterator<com.disney.wdpro.commons.adapter.g> it = listN0.iterator();
            while (it.hasNext()) {
                notifyItemInserted(this.items.indexOf(it.next()));
            }
        } else {
            notifyItemChanged(this.items.indexOf(this.selectedPartyMembersSection));
        }
        this.viewTypesToAnimate.addAll(listJ0);
        Iterator<T> it2 = listJ0.iterator();
        while (it2.hasNext()) {
            notifyItemInserted(this.items.indexOf(it2.next()));
        }
        this.listener.j(true);
    }

    public static /* synthetic */ int d0() {
        return 10045;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public void w0(List<T> list) {
        notifyItemChanged(r0());
        h0(list);
        updateList();
        k kVarQ0 = q0();
        List<com.disney.wdpro.commons.adapter.g> listN0 = n0();
        this.viewTypesToAnimate.add(kVarQ0);
        this.viewTypesToAnimate.addAll(kVarQ0.f());
        this.viewTypesToAnimate.addAll(listN0);
        notifyItemRangeInserted(p0(), kVarQ0.f().size() + 1 + listN0.size());
        this.listener.j(true);
    }

    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.android.mdx.views.anim.a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(i)).onCreateViewHolder(viewGroup);
    }

    protected abstract void B0(T t);

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.f.b
    public int C(PartyMemberModel partyMemberModel) {
        return this.selectedPartyMembersSection.g(partyMemberModel);
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c.a
    public void M(com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c cVar) {
        int iIndexOf = this.items.indexOf(cVar);
        updateList();
        notifyItemRangeRemoved(iIndexOf, 2);
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.f.b
    public void U(PartyMemberModel partyMemberModel) {
        String string;
        boolean Z = Z(partyMemberModel);
        boolean z = !Z;
        if (Z) {
            this.selectedPartyMembersSection.j(partyMemberModel);
            string = this.context.getString(vk.k.accessibility_choose_party_removing_member);
        } else {
            B0(partyMemberModel);
            string = this.context.getString(vk.k.accessibility_choose_party_adding_member);
        }
        f0(partyMemberModel, z);
        com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(this.context);
        String strE = partyMemberModel.e();
        String strTrim = C4Constants.LogDomain.DEFAULT;
        String strTrim2 = strE == null ? C4Constants.LogDomain.DEFAULT : partyMemberModel.e().trim();
        if (partyMemberModel.h() != null) {
            strTrim = partyMemberModel.h().trim();
        }
        dVar.f(string).f(com.google.common.base.l.k(" ").g(strTrim2, strTrim, new Object[0]).trim());
        e0(dVar.toString());
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c.a
    public void V(com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c cVar) {
        updateList();
        notifyItemRangeInserted(this.items.indexOf(cVar), 2);
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.f.b
    public int Y(PartyMemberModel partyMemberModel) {
        return k0().indexOf(partyMemberModel);
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.f.b
    public boolean Z(PartyMemberModel partyMemberModel) {
        return this.selectedPartyMembersSection.e(partyMemberModel);
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.add_guest.c.b
    public void b() {
        this.listener.b();
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.g.a
    public void d(boolean z) {
        String string;
        this.selectAllViewType.b(z);
        final int iK = this.selectedPartyMembersSection.k();
        if (z) {
            string = this.context.getString(vk.k.accessibility_choose_party_adding_all_member);
            int iFindFirstVisibleItemPosition = this.layoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.layoutManager.findLastVisibleItemPosition();
            k kVarQ0 = q0();
            int iIndexOf = this.items.indexOf(kVarQ0);
            boolean z2 = iIndexOf >= iFindFirstVisibleItemPosition && iIndexOf <= iFindLastVisibleItemPosition;
            if (z2) {
                this.animator.n(new com.disney.wdpro.android.mdx.views.anim.h.f() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.b
                    public final void animationsFinished() {
                        this.a.v0(iK);
                    }
                });
            }
            this.viewTypesToAnimate.add(kVarQ0);
            this.viewTypesToAnimate.addAll(kVarQ0.f());
            this.items.remove(kVarQ0);
            this.items.removeAll(kVarQ0.f());
            List<com.disney.wdpro.commons.adapter.g> listN0 = n0();
            if (iK != 0 || listN0.isEmpty()) {
                notifyItemRangeRemoved(iIndexOf, kVarQ0.f().size() + 1);
            } else {
                this.viewTypesToAnimate.addAll(listN0);
                this.items.removeAll(listN0);
                notifyItemRangeRemoved(iIndexOf, kVarQ0.f().size() + 1 + listN0.size());
            }
            if (!z2) {
                v0(iK);
            }
            this.listener.c();
        } else {
            string = this.context.getString(vk.k.accessibility_choose_party_removing_all_member);
            if (iK > 0) {
                final ArrayList arrayListJ = q1.j(this.selectedPartyMembersSection.f());
                this.animator.n(new com.disney.wdpro.android.mdx.views.anim.h.f() { // from class: com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.c
                    public final void animationsFinished() {
                        this.a.w0(arrayListJ);
                    }
                });
                List<com.disney.wdpro.commons.adapter.g> listN1 = n0();
                this.viewTypesToAnimate.addAll(listN1);
                this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
                this.viewTypesToAnimate.addAll(this.selectedPartyMembersSection.f());
                int iIndexOf2 = this.items.indexOf(this.selectedPartyMembersSection);
                this.items.remove(this.selectedPartyMembersSection);
                this.items.removeAll(this.selectedPartyMembersSection.f());
                this.items.removeAll(listN1);
                this.selectedPartyMembersSection.d();
                notifyItemRangeRemoved(iIndexOf2, arrayListJ.size() + 1 + listN1.size());
                this.listener.c();
            }
        }
        e0(string);
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c.a
    public void e(com.disney.wdpro.commons.adapter.g gVar) {
        int iIndexOf = this.items.indexOf(gVar);
        updateList();
        notifyItemRemoved(iIndexOf);
    }

    protected void e0(String str) {
        if (this.accessibilityManager.isEnabled()) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
            accessibilityEventObtain.getText().add(str);
            accessibilityEventObtain.setPackageName(this.context.getPackageName());
            this.accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain);
        }
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.f.b
    public int f() {
        return k0().size();
    }

    protected void f0(T t, boolean z) {
        this.viewTypesToAnimate.add(t);
        if (z) {
            this.selectedPartyMembersSection.c(t);
        } else {
            g0(t);
        }
        this.listener.j(false);
        this.listener.c();
        if (this.selectAllViewType.b(k0().isEmpty())) {
            notifyItemChanged(this.items.indexOf(this.selectAllViewType));
        }
        if (this.selectedPartyMembersSection.i()) {
            return;
        }
        this.viewTypesToAnimate.add(this.selectedPartyMembersSection);
        notifyItemChanged(this.items.indexOf(this.selectedPartyMembersSection));
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.models.choose_party.c.a
    public void g(com.disney.wdpro.commons.adapter.g gVar) {
        updateList();
        notifyItemInserted(this.items.indexOf(gVar));
    }

    protected abstract void g0(T t);

    public int getHeaderType(int i) {
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(i);
        if (!(gVar instanceof PartyMemberModel)) {
            if (gVar instanceof k) {
                return gVar.getViewType();
            }
            return -1;
        }
        p pVarP = g0.q(o0()).p(k.q((PartyMemberModel) gVar));
        if (pVarP.d()) {
            return ((k) pVarP.c()).getViewType();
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
        if (i == 10046) {
            return this.selectedPartyMembersSection;
        }
        return null;
    }

    protected abstract void h0(List<T> list);

    public boolean isHeader(int i) {
        return this.items.get(i) instanceof k;
    }

    @Override // com.disney.wdpro.android.mdx.commons.delegates_adapter.adapters.choose_party.f.b
    public int j() {
        return this.selectedPartyMembersSection.k();
    }

    protected abstract List<T> j0();

    protected abstract List<T> k0();

    protected abstract int l0();

    public com.disney.wdpro.android.mdx.views.anim.h m0() {
        return this.animator;
    }

    protected abstract List<com.disney.wdpro.commons.adapter.g> n0();

    protected List<k> o0() {
        return q1.l(new k[]{this.selectedPartyMembersSection});
    }

    protected abstract int p0();

    protected abstract k q0();

    protected abstract int r0();

    public List<T> s0() {
        return (List<T>) this.selectedPartyMembersSection.f();
    }

    protected abstract int t0();

    protected boolean u0() {
        return true;
    }

    protected abstract void updateList();

    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public void onBindHeaderViewHolder(com.disney.wdpro.android.mdx.views.anim.a aVar, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(sectionByViewType.getViewType())).onBindViewHolder(aVar, sectionByViewType);
        }
    }

    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public void onBindStickyHeaderViewHolder(com.disney.wdpro.android.mdx.views.anim.a aVar, int i) {
        com.disney.wdpro.commons.adapter.g sectionByViewType = getSectionByViewType(i);
        if (sectionByViewType != null) {
            ((ql.a) this.delegateAdapters.e(sectionByViewType.getViewType())).onBindStickyHeaderViewHolder(aVar, sectionByViewType);
        }
    }

    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(com.disney.wdpro.android.mdx.views.anim.a aVar, int i) {
        com.disney.wdpro.commons.adapter.g gVar = this.items.get(i);
        boolean zContains = this.viewTypesToAnimate.contains(gVar);
        aVar.setAnimate(zContains);
        ((com.disney.wdpro.commons.adapter.c) this.delegateAdapters.e(gVar.getViewType())).onBindViewHolder(aVar, gVar);
        if (zContains) {
            this.viewTypesToAnimate.remove(gVar);
        }
    }
}
