package com.disney.wdpro.ticketcommerce.ui.adapters;

import androidx.collection.m1;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.ticketcommerce.ui.model.ProductType;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0002J\u0006\u0010\u000b\u001a\u00020\nJ\u0014\u0010\f\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u0006\u0010\u0010\u001a\u00020\nJ\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/BaseCommerceRecyclerViewAdapter;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeDelegateListener;", "listener", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter$TicketTypeAdapterListener;", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter$TicketTypeAdapterListener;)V", "ticketTypeViewDelegateAdapter", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter;", "initDelegateAdapters", "", "removeAll", "addTicketTypes", "ticketTypeItemList", "", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", "unselectAllTicketTypes", "onTicketTypeSelected", "position", "", "isSelected", "", "onLearnMoreClicked", "generalDynamicDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "TicketTypeAdapterListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTicketTypeAdapter extends BaseCommerceRecyclerViewAdapter implements KTicketTypeViewDelegateAdapter.TicketTypeDelegateListener {

    @NotNull
    private final TicketTypeAdapterListener listener;

    @Nullable
    private KTicketTypeViewDelegateAdapter ticketTypeViewDelegateAdapter;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeAdapter$TicketTypeAdapterListener;", "", "onTicketTypeSelected", "", "ticketTypeItem", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "onLearnMoreClicked", "generalDynamicDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketTypeAdapterListener {
        void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription);

        void onTicketTypeSelected(@NotNull TicketTypeItem ticketTypeItem);
    }

    public KTicketTypeAdapter(@NotNull TicketTypeAdapterListener ticketTypeAdapterListener) {
        Intrinsics.checkNotNullParameter(ticketTypeAdapterListener, "listener");
        this.listener = ticketTypeAdapterListener;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = new m1(0, 1, (DefaultConstructorMarker) null);
        initDelegateAdapters();
    }

    private final void initDelegateAdapters() {
        KTicketTypeViewDelegateAdapter kTicketTypeViewDelegateAdapter = new KTicketTypeViewDelegateAdapter(this);
        this.ticketTypeViewDelegateAdapter = kTicketTypeViewDelegateAdapter;
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RecyclerViewConstants.TICKET_TYPE_ITEM, kTicketTypeViewDelegateAdapter);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RecyclerViewConstants.TICKET_TYPE_ITEM, this.ticketTypeViewDelegateAdapter);
    }

    public final void addTicketTypes(@NotNull List<? extends ProductType> ticketTypeItemList) {
        Intrinsics.checkNotNullParameter(ticketTypeItemList, "ticketTypeItemList");
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(ticketTypeItemList);
        notifyItemRangeChanged(0, ((com.disney.wdpro.commons.adapter.e) this).items.size());
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeViewDelegateAdapter.TicketTypeDelegateListener
    public void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription) {
        Intrinsics.checkNotNullParameter(generalDynamicDescription, "generalDynamicDescription");
        this.listener.onLearnMoreClicked(generalDynamicDescription);
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeViewDelegateAdapter.TicketTypeDelegateListener
    public void onTicketTypeSelected(int position, boolean isSelected) {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        com.disney.wdpro.commons.adapter.g gVar = list != null ? (com.disney.wdpro.commons.adapter.g) list.get(position) : null;
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem");
        TicketTypeItem ticketTypeItem = (TicketTypeItem) gVar;
        if (ticketTypeItem.getIsSelected() || !ticketTypeItem.getIsEligible()) {
            return;
        }
        this.listener.onTicketTypeSelected(ticketTypeItem);
        for (com.disney.wdpro.commons.adapter.g gVar2 : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar2 instanceof TicketTypeItem) {
                TicketTypeItem ticketTypeItem2 = (TicketTypeItem) gVar2;
                if (ticketTypeItem2.getIsSelected()) {
                    ticketTypeItem2.setSelected(false);
                    notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(gVar2));
                    break;
                }
            }
        }
        ticketTypeItem.setSelected(true);
        notifyItemChanged(position);
    }

    public final void removeAll() {
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
    }

    public final void unselectAllTicketTypes() {
        for (com.disney.wdpro.commons.adapter.g gVar : ((com.disney.wdpro.commons.adapter.e) this).items) {
            if (gVar instanceof TicketTypeItem) {
                ((TicketTypeItem) gVar).setSelected(false);
                notifyItemChanged(((com.disney.wdpro.commons.adapter.e) this).items.indexOf(gVar));
            }
        }
    }
}
