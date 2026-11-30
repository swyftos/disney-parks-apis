package com.disney.wdpro.ticket_sales_managers.adapters;

import android.content.Context;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlement;
import com.disney.wdpro.base_sales_ui_lib.maxpass.model.TicketUpgradeEntitlementManager;
import com.disney.wdpro.ticket_sales_managers.models.PartyMember;
import com.disney.wdpro.ticket_sales_managers.models.PartyMembersSection;
import com.disney.wdpro.ticket_sales_managers.models.SectionViewType;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticket_sales_managers.models.ViewTypeDelegateAdapter;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes13.dex */
public class PartyFilterAdapter extends RecyclerView.h<RecyclerView.g0> implements PartyMember.PartyMemberStatusChangedListener, SectionViewType.SectionUpdateListener<PartyMembersSection, PartyMember> {
    private static final int SECTION_MEMBER_WITH_HEADER_SIZE = 2;
    private static final boolean SHOULD_NOTIFY = true;
    private final PartyMembersSection allSetPartyMembersSection;
    private final SparseArray<ViewTypeDelegateAdapter> delegateAdapters;
    private final ArrayList<ViewType> items;
    private final PartyMembersSection selectedPartyMembersSection;
    private final PartyMembersSection unSelectedPartyMembersSection;

    /* JADX INFO: renamed from: com.disney.wdpro.ticket_sales_managers.adapters.PartyFilterAdapter$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$base_sales_ui_lib$maxpass$model$TicketUpgradeEntitlement$EntitlementState;

        static {
            int[] iArr = new int[TicketUpgradeEntitlement.EntitlementState.values().length];
            $SwitchMap$com$disney$wdpro$base_sales_ui_lib$maxpass$model$TicketUpgradeEntitlement$EntitlementState = iArr;
            try {
                iArr[TicketUpgradeEntitlement.EntitlementState.HAS_UPGRADED_ENTITLEMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$maxpass$model$TicketUpgradeEntitlement$EntitlementState[TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$base_sales_ui_lib$maxpass$model$TicketUpgradeEntitlement$EntitlementState[TicketUpgradeEntitlement.EntitlementState.NOT_CHOSEN_FOR_UPGRADE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public PartyFilterAdapter(Context context, TicketUpgradeEntitlementManager ticketUpgradeEntitlementManager) {
        SparseArray<ViewTypeDelegateAdapter> sparseArray = new SparseArray<>();
        this.delegateAdapters = sparseArray;
        this.items = q1.i();
        sparseArray.put(0, new PartyMemberDelegateAdapter());
        sparseArray.put(1, new PartyMembersSectionDelegateAdapter());
        ArrayList arrayListI = q1.i();
        ArrayList arrayListI2 = q1.i();
        ArrayList arrayListI3 = q1.i();
        for (TicketUpgradeEntitlement ticketUpgradeEntitlement : ticketUpgradeEntitlementManager.getAllEntitlements()) {
            PartyMember partyMember = new PartyMember(ticketUpgradeEntitlement, this, ticketUpgradeEntitlementManager);
            int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$base_sales_ui_lib$maxpass$model$TicketUpgradeEntitlement$EntitlementState[ticketUpgradeEntitlement.getEntitlementState().ordinal()];
            if (i == 1) {
                arrayListI3.add(partyMember);
            } else if (i == 2) {
                arrayListI.add(partyMember);
            } else {
                if (i != 3) {
                    throw new IllegalStateException("Entitlement is in unknown state.");
                }
                arrayListI2.add(partyMember);
            }
        }
        this.selectedPartyMembersSection = new PartyMembersSection(context, SectionViewType.SectionType.SELECTED_PARTY_MEMBERS, this, arrayListI);
        this.unSelectedPartyMembersSection = new PartyMembersSection(context, SectionViewType.SectionType.UNSELECTED_MEMBERS, this, arrayListI2);
        this.allSetPartyMembersSection = new PartyMembersSection(context, SectionViewType.SectionType.ALL_SET_MEMBERS, this, arrayListI3);
        updateList();
    }

    private void updateList() {
        this.items.clear();
        if (!this.selectedPartyMembersSection.isEmpty()) {
            this.items.add(this.selectedPartyMembersSection);
            this.items.addAll(this.selectedPartyMembersSection.getSectionItemViews());
        }
        if (!this.unSelectedPartyMembersSection.isEmpty()) {
            this.items.add(this.unSelectedPartyMembersSection);
            this.items.addAll(this.unSelectedPartyMembersSection.getSectionItemViews());
        }
        if (this.allSetPartyMembersSection.isEmpty()) {
            return;
        }
        this.items.add(this.allSetPartyMembersSection);
        this.items.addAll(this.allSetPartyMembersSection.getSectionItemViews());
    }

    public void chooseAllPartyMembers(boolean z) {
        Iterator it = new ArrayList((z ? this.unSelectedPartyMembersSection : this.selectedPartyMembersSection).getSectionItemViews()).iterator();
        while (it.hasNext()) {
            ((PartyMember) it.next()).changeStatus(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int getItemViewType(int i) {
        return this.items.get(i).getViewType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void onBindViewHolder(RecyclerView.g0 g0Var, int i) {
        this.delegateAdapters.get(this.items.get(i).getViewType()).onBindViewHolder(g0Var, this.items.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.delegateAdapters.get(i).onCreateViewHolder(viewGroup);
    }

    @Override // com.disney.wdpro.ticket_sales_managers.models.PartyMember.PartyMemberStatusChangedListener
    public void onPartyMemberStatusChanged(PartyMember partyMember) {
        if (partyMember.getEntitlement().getEntitlementState() == TicketUpgradeEntitlement.EntitlementState.CHOSEN_FOR_UPGRADE) {
            this.unSelectedPartyMembersSection.removeSectionItem(partyMember, SHOULD_NOTIFY);
            this.selectedPartyMembersSection.addSectionItem(partyMember, SHOULD_NOTIFY);
        } else {
            this.selectedPartyMembersSection.removeSectionItem(partyMember, SHOULD_NOTIFY);
            this.unSelectedPartyMembersSection.addSectionItem(partyMember, SHOULD_NOTIFY);
        }
    }

    @Override // com.disney.wdpro.ticket_sales_managers.models.SectionViewType.SectionUpdateListener
    public void onSectionItemInserted(PartyMembersSection partyMembersSection, PartyMember partyMember, boolean z) {
        updateList();
        if (z) {
            notifyItemRangeInserted(this.items.indexOf(partyMembersSection), 2);
        } else {
            notifyItemInserted(this.items.indexOf(partyMember));
            notifyItemChanged(this.items.indexOf(partyMembersSection));
        }
    }

    @Override // com.disney.wdpro.ticket_sales_managers.models.SectionViewType.SectionUpdateListener
    public void onSectionItemRemoved(PartyMembersSection partyMembersSection, PartyMember partyMember, boolean z) {
        if (z) {
            notifyItemRangeRemoved(this.items.indexOf(partyMembersSection), 2);
        } else {
            notifyItemRemoved(this.items.indexOf(partyMember));
            notifyItemChanged(this.items.indexOf(partyMembersSection));
        }
        updateList();
    }
}
